package com.app.nimap.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.app.nimap.entity.Categories;
import com.app.nimap.repository.CategoryRepository;

@RestController
public class CategoryController {

	@Autowired
	CategoryRepository categoryRepository;

	// Get All Categories
	// http://localhost:8080/api/categories?page=3
	@GetMapping("/api/categories")
	public Page<Categories> getAllCategories(@RequestParam(defaultValue = "0") int page) {
		int pageSize = 5;
		Pageable pageable = PageRequest.of(page, pageSize);
		return categoryRepository.findAll(pageable);
	}

	// get Category by Id
	// http://localhost:8080/api/categories/{di}
	@GetMapping("/api/categories/{di}")
	public Categories getCategory(@PathVariable int di) {
		Categories categories = categoryRepository.findById(di)
				.orElseThrow(() -> new RuntimeException("Category not found with ID: " + di));
		return categories;
	}

	// save Category
	// http://localhost:8080/api/categories
	@PostMapping(path = "/api/categories")
	@ResponseStatus(code = HttpStatus.CREATED)
	public Categories addCategory(@RequestBody Categories categories) {
		return categoryRepository.save(categories);
	}

	// update Category
	// http://localhost:8080/api/categories/{di}
	@PutMapping("/api/categories/{di}")
	public Categories updateCategory(@PathVariable int di) {
		Categories categories = categoryRepository.findById(di)
				.orElseThrow(() -> new RuntimeException("Category not found with ID: " + di));
		categories.setName("Make");
		categoryRepository.save(categories);
		return categories;
	}

	// delete Category by Id
	// http://localhost:8080/api/categories/{di}
	@DeleteMapping("/api/categories/{di}")
	public Categories removeCategory(@PathVariable int di) {
		Categories categories = categoryRepository.findById(di)
				.orElseThrow(() -> new RuntimeException("Category not found with ID: " + di));
		categoryRepository.delete(categories);
		return categories;
	}

}
