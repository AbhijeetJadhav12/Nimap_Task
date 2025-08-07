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
import com.app.nimap.entity.Product;
import com.app.nimap.repository.CategoryRepository;
import com.app.nimap.repository.ProductRepository;

@RestController
public class ProductController {

	@Autowired
	ProductRepository prodRepository;

	@Autowired
	private CategoryRepository categoryRepo;

	// get all Products
	// http://localhost:8080/api/products?page=2
	@GetMapping("/api/products")
	public Page<Product> getAllProducts(@RequestParam(defaultValue = "0") int page) {
		int defaultSize = 5;
		Pageable pageable = PageRequest.of(page, defaultSize);
		return prodRepository.findAll(pageable);
	}

	// get Product By Id
	// http://localhost:8080/api/products/{di}
	@GetMapping("/api/products/{id}")
	@ResponseStatus(code = HttpStatus.CREATED)
	public Product getProduct(@PathVariable int id) {
		Product product = prodRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Product not found with ID: " + id));
		return product;
	}

	// add Product
	// http://localhost:8080/api/products
	@PostMapping(path = "/api/products")
	@ResponseStatus(code = HttpStatus.CREATED)
	public Product addProduct(@RequestBody Product product) {
		int categoryId = product.getCategory().getCategory_id();
		Categories category = categoryRepo.findById(categoryId)
				.orElseThrow(() -> new RuntimeException("Category not found"));

		product.setCategory(category);
		return prodRepository.save(product);
	}

	// update Product
	// http://localhost:8080/api/products/{di}
	@PutMapping("/api/products/{di}")
	@ResponseStatus(code = HttpStatus.CREATED)
	public Product updateProduct(@PathVariable int di) {
		Product product = prodRepository.findById(di)
				.orElseThrow(() -> new RuntimeException("Product not found with ID: " + di));
		product.setProduct_name("Rupali");
		product.setPrice(3000.00);
		prodRepository.save(product);
		return product;
	}

	// Delete Product
	// http://localhost:8080/api/products/{di}
	@DeleteMapping("/api/products/{di}")
	public Product deleteProduct(@PathVariable int di) {
		Product product = prodRepository.findById(di)
				.orElseThrow(() -> new RuntimeException("Product not found with ID: " + di));
		prodRepository.delete(product);
		return product;
	}

}
