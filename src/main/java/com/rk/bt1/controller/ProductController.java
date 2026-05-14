package com.rk.bt1.controller;

import com.rk.bt1.dto.ProductResponse;
import com.rk.bt1.service.ProductService;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.util.List;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/search")
    public List<ProductResponse> searchProducts(@RequestParam @NotBlank String category, @RequestParam @Min(0) Double maxPrice) {
        return productService.findAvailableProducts(category, maxPrice);
    }
}
