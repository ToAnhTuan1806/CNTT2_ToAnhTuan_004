package com.example.product_app_004.service;

import com.example.product_app_004.model.entity.Product;
import org.springframework.data.domain.Page;

public interface ProductService {
    Page<Product> getAll(String keyword, int page, String sortField, String sortDir);
    Product getById(long id);
    void save(Product product);
    void delete(Long id);
}
