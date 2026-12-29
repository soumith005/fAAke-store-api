package com.soumith.producthub.dto;

import com.soumith.producthub.entity.Product;
import java.math.BigDecimal;

public record ProductResponse(Long id, String title, BigDecimal price, String category,
                              String description, String imageUrl) {
    public static ProductResponse from(Product product) {
        return new ProductResponse(product.getId(), product.getTitle(), product.getPrice(),
                product.getCategory(), product.getDescription(), product.getImageUrl());
    }
}
