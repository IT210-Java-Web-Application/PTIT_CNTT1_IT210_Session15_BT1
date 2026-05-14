package com.rk.bt1.config;

import com.rk.bt1.entity.Product;
import com.rk.bt1.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initData(ProductRepository productRepository) {
        return args -> productRepository.saveAll(java.util.List.of(
                new Product("iPhone A", "Điện thoại", 9500000D, 3),
                new Product("Samsung B", "Điện thoại", 10000000D, 5),
                new Product("Xiaomi C", "Điện thoại", 8000000D, 0),
                new Product("Laptop D", "Laptop", 9000000D, 4)
        ));
    }
}
