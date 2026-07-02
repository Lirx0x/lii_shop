package com.example.lii_shop.controller;

import com.example.lii_shop.entity.Category;
import com.example.lii_shop.entity.Product;
import com.example.lii_shop.mapper.CategoryMapper;
import com.example.lii_shop.service.ProductService;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class PageController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryMapper categoryMapper;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "welcome";
    }

    @GetMapping("/products")
    public String products(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "5") Integer pageSize,
            @RequestParam(required = false) Integer categoryId,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            Model model) {

        // 分页查询
        PageInfo<Product> pageInfo = productService.getProductsByPage(pageNum, pageSize, categoryId, keyword, minPrice, maxPrice);
        model.addAttribute("pageInfo", pageInfo);

        // 分类列表（用于下拉框）
        List<Category> categoryList = categoryMapper.findAll();
        model.addAttribute("categoryList", categoryList);

        // 回显搜索条件
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("keyword", keyword);
        model.addAttribute("minPrice", minPrice);
        model.addAttribute("maxPrice", maxPrice);

        return "products";
    }

    @GetMapping("/categories")
    public String categories() {
        return "categories";
    }
    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
