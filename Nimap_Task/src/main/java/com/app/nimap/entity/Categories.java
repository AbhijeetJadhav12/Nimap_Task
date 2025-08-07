package com.app.nimap.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "category")
public class Categories {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	 int category_id;

	@Column(name = "category_name")
	private String name;

	@OneToMany(mappedBy = "category", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//	@JsonManagedReference("category-product")
	@JsonBackReference
	private List<Product> products;

	public Categories() {
		super();
	}

	public Categories(int category_id, String name, List<Product> products) {
		super();
		this.category_id = category_id;
		this.name = name;
		this.products = products;
	}

	public int getCategory_id() {
		return category_id;
	}

	public void setCategory_id(int category_id) {
		this.category_id = category_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Product> getProducts() {
		return products;
	}

	public void setProducts(List<Product> products) {
		this.products = products;
	}

	@Override
	public String toString() {
		return "Categories [category_id=" + category_id + ", name=" + name + ", products=" + products + "]";
	}
}
