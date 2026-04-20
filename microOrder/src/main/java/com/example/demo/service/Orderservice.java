package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.demo.dto.Orderdto;
import com.example.demo.dto.Productdto;
import com.example.demo.dto.Userdto;
import com.example.demo.modal.Order;
import com.example.demo.repo.Orderrepo;

@Service
public class Orderservice {

	@Autowired
	private Orderrepo orderrepo;
	@Autowired
	private WebClient webClient;
	
	//insert
	public Order insert(Order order) {
		return orderrepo.save(order);
	}
	
	
	public Orderdto getOrderDto (int id) {
	
		Order order = orderrepo.findById(id).orElseThrow(()->new RuntimeException("Order Id not found"));
		
		Userdto userdto = webClient.get()
				.uri("http://localhost:8087/users/"+order.getUid())
				.retrieve().bodyToMono(Userdto.class).block();
		
		Productdto productdto = webClient.get()
				.uri("http://localhost:8088/product/"+order.getPid())
				.retrieve().bodyToMono(Productdto.class).block();
		
		Orderdto dto = new Orderdto();
		
		dto.setOid(order.getOid());
		dto.setOQuantity(order.getOQuantity());
		dto.setOStatus(order.getOStatus());
		dto.setUserdto(userdto);
		dto.setProductdto(productdto);
		
		return dto;
		
	}
	
}
