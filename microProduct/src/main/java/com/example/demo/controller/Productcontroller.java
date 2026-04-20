package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.modal.Product;
import com.example.demo.service.Productservice;

@RestController
public class Productcontroller {

	@Autowired
	private Productservice productservice;
	
	@PostMapping("/product")
	public Product insert(@RequestBody Product product) {
		return productservice.insert(product);
	}
	
	@PutMapping("/product/{id}")
	public Product update(@RequestBody Product product,@PathVariable int id) {
		return productservice.update(product, id);
	}
	
	@DeleteMapping("/product/{id}")
	public void delete(@PathVariable int id) {
		productservice.delete(id);
	}
	
	@GetMapping("/product/{id}")
	public Product singlefetch(@PathVariable int id) {
		return productservice.singlefetch(id);
	}
	
	@GetMapping("/product")
	public List<Product> allfetch() {
		return productservice.allfetch();
	}
}
