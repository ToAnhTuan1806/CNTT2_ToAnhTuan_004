package com.example.product_app_004.repository;

import com.example.product_app_004.model.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @Query("select p from Product p where lower(p.productName) " +
            "like lower(concat('%', :kw, '%') ) " +
            "or lower(p.category) like lower(concat('%', :kw, '%'))")
    Page<Product> search(@Param("kw") String keyword, Pageable pageable);
}
