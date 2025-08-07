package com.app.nimap.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.nimap.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

}
