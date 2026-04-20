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

import com.example.demo.model.User;
import com.example.demo.service.Userservice;

@RestController
public class Usercontroller {
	
	@Autowired
	private Userservice userservice;
	
	@PostMapping("/users")
	public User insert(@RequestBody User user) {
		return userservice.insert(user);
	}
	
	@PutMapping("/users/{id}")
	public User update(@RequestBody User user,@PathVariable int id) {
		return userservice.update(user, id);
	}
	
	@DeleteMapping("/users/{id}")
	public void delete(@PathVariable int id) {
		userservice.delete(id);
	}
	
	@GetMapping("/users/{id}")
	public User singlefetch(@PathVariable int id) {
		return userservice.singlefetch(id);
	}
	
	@GetMapping("/users")
	public List<User> allfetch(){
		return userservice.allfetch();
	}
}
