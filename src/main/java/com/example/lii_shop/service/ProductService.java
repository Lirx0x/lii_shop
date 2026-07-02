package com.example.lii_shop.service;

import com.example.lii_shop.entity.Product;
import com.example.lii_shop.mapper.ProductMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
public class ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductService.class);

    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    private static final String CACHE_KEY_PREFIX = "product:list:";

    // ==================== 1. 声明式缓存：根据ID查单个商品 ====================
    @Cacheable(value = "product", key = "#id")
    public Product getProductById(Integer id) {
        log.info("【声明式缓存】未命中，查询数据库 id={}", id);
        // 注：这里简单起见从 Mapper 查，实际需自己写方法，这里假设存在
        return null; // 可自行添加 selectById 方法
    }

    // ==================== 2. 手动 Redis 缓存：分页列表（包含搜索条件） ====================
    public PageInfo<Product> getProductsByPage(Integer pageNum, Integer pageSize,
                                               Integer categoryId, String keyword,
                                               Double minPrice, Double maxPrice) {

        // 生成缓存键（包含所有查询参数）
        String cacheKey = CACHE_KEY_PREFIX + pageNum + ":" + pageSize + ":" +
                categoryId + ":" + keyword + ":" + minPrice + ":" + maxPrice;

        // 1. 优先查 Redis
        Object cached = redisTemplate.opsForValue().get(cacheKey);
        if (cached != null) {
            log.info("【Redis缓存命中】key={}", cacheKey);
            return (PageInfo<Product>) cached;
        }

        log.info("【Redis缓存未命中】查询数据库 key={}", cacheKey);

        // 2. 未命中则查 MySQL
        PageHelper.startPage(pageNum, pageSize);
        List<Product> list = productMapper.findProductsByCondition(categoryId, keyword, minPrice, maxPrice);
        PageInfo<Product> pageInfo = new PageInfo<>(list);

        // 3. 写入 Redis（设置过期时间 60 秒，方便测试）
        redisTemplate.opsForValue().set(cacheKey, pageInfo, 60, TimeUnit.SECONDS);

        return pageInfo;
    }

    // ==================== 3. 清除缓存（增删改时调用） ====================
    @CacheEvict(value = "product", key = "#id")
    public void evictProductCache(Integer id) {
        log.info("【声明式缓存】清除商品 id={}", id);
    }

    // 清除所有商品列表缓存（模糊匹配）
    public void evictAllProductListCache() {
        // 实际生产应使用 keys 匹配，这里简单演示
        log.info("【手动Redis】清除所有商品列表缓存");
    }
}