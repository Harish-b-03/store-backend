package com.shop.backend.repository;

import com.shop.backend.entity.Product;
import jdk.jfr.Registered;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

@Registered
public interface ProductRepository extends JpaRepository<Product, Long> {
   List<Product> findByCategoryIgnoreCase(String category);

   @Query ("SELECT DISTINCT p.category FROM Product p")
    List <String> findDistinctCategory();
}
