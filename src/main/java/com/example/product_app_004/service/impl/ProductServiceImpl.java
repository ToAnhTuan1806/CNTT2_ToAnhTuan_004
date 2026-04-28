package com.example.product_app_004.service.impl;

import org.springframework.stereotype.Service;
import com.example.product_app_004.model.entity.Product;
import com.example.product_app_004.repository.ProductRepository;
import com.example.product_app_004.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository repo;

    @Override
    public Page<Product> getAll(String keyword, int page, String sortField, String sortDir) {
        Pageable pageable = PageRequest.of(page, 5,
                sortDir.equals("asc")? Sort.by(sortField).ascending(): Sort.by(sortField).descending());
        if (keyword != null && !keyword.trim().isEmpty()) {
            return repo.search(keyword, pageable);
        }
        return repo.findAll(pageable);
    }

    @Override
    public Product getById(long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void save(Product product) {
        repo.save(product);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
