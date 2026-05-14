package com.rk.bt1.service;

import com.rk.bt1.dto.ProductResponse;
import com.rk.bt1.repository.ProductRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductResponse> findAvailableProducts(String category, Double maxPrice) {
        return productRepository.findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(category, maxPrice, 0).stream().map(ProductResponse::from).toList();
    }
}
