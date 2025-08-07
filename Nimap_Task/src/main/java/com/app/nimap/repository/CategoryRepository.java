package com.app.nimap.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.nimap.entity.Categories;

public interface CategoryRepository extends JpaRepository<Categories, Integer> {

}
