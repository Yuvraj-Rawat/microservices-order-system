package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.Orderdto;
import com.example.demo.modal.Order;
import com.example.demo.service.Orderservice;

@RestController
public class Ordercontroller {

	@Autowired
	private Orderservice orderservice;
	
	@PostMapping("/orders")
	public Order insert(@RequestBody Order order) {
		return orderservice.insert(order);
	}
	
	@GetMapping("/orders/{id}")
	public Orderdto fetchcustprod(@PathVariable int id) {
		return orderservice.getOrderDto(id);
	}
	
}
