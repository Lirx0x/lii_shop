package com.example.lii_shop.mapper;

import com.example.lii_shop.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface ProductMapper {

    @Select("<script>" +
            "SELECT p.*, c.name AS category_name " +
            "FROM product p " +
            "LEFT JOIN category c ON p.cat_id = c.id " +
            "<where>" +
            "  <if test='categoryId != null and categoryId != 0'>" +
            "    AND p.cat_id = #{categoryId}" +
            "  </if>" +
            "  <if test='keyword != null and keyword != \"\"'>" +
            "    AND p.name LIKE CONCAT('%', #{keyword}, '%')" +
            "  </if>" +
            "  <if test='minPrice != null'>" +
            "    AND p.price &gt;= #{minPrice}" +
            "  </if>" +
            "  <if test='maxPrice != null'>" +
            "    AND p.price &lt;= #{maxPrice}" +
            "  </if>" +
            "</where>" +
            "ORDER BY p.id" +
            "</script>")
    List<Product> findProductsByCondition(Integer categoryId, String keyword, Double minPrice, Double maxPrice);
}