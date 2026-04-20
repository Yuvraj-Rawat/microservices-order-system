package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.modal.Product;
import com.example.demo.repo.Productrepo;

@Service
public class Productservice {

	@Autowired
	private Productrepo productrepo;

	// insert
	public Product insert(Product product) {
		return productrepo.save(product);
	}

	// update
	public Product update(Product product, int id) {
		Product existing = productrepo.findById(id).orElseThrow(() -> new RuntimeException("Product not Exist"));

		if (existing != null) {
			existing.setPid(product.getPid());
			existing.setPname(product.getPname());
			existing.setPdescription(product.getPdescription());
			existing.setPprice(product.getPprice());
			existing.setStock(product.getStock());
			return productrepo.save(existing);
		}
		return null;
	}

	// delete
	public String delete(int id) {

		if (productrepo.existsById(id)) {
			productrepo.deleteById(id);
			return "Product Deleted";
		}
		return "Product not Exist";
	}
	
	//single fetch
	public Product singlefetch(int id) {
		return productrepo.findById(id).orElseThrow(()->new RuntimeException("Product not exist"));
	}

	//all fetch
	public List<Product> allfetch(){
		List<Product> list = new ArrayList<>();
		productrepo.findAll().forEach(list::add);
		return list; 
	}
	
}
