package com.shop.backend.service;

import com.shop.backend.entity.Product;
import com.shop.backend.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    public Product getProductById(Long id) {
        Optional<Product> product = productRepository.findById(id);
        return product.orElse(null);
    }
    public List<String> getAllCategories() {
        return productRepository.findDistinctCategory();
    }

    // ── GET /products/category/{category} ────────────────────────
    public List<Product> getProductsByCategory(String category, Integer limit) {
        List<Product> products = productRepository.findByCategoryIgnoreCase(category);
        if (limit != null && limit > 0 && limit < products.size()) {
            return products.subList(0, limit);
        }
        return products;
    }

}


