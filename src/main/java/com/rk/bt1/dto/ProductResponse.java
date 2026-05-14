package com.rk.bt1.dto;

import com.rk.bt1.entity.Product;

public record ProductResponse(
        Long id,
        String name,
        String category,
        Double price,
        Integer stockQuantity
) {

    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getCategory(),
                product.getPrice(),
                product.getStockQuantity()
        );
    }
}
