package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.model.User;
import com.example.demo.repo.Userrepo;

@Service
public class Userservice {

	@Autowired
	private Userrepo userrepo; 
	
	// Insert
	public User insert(User user) {
		return userrepo.save(user);
	}
	
	//Update
	public User update(User user, int id) {
		User existing = userrepo.findById(id).orElseThrow(()->new RuntimeException("Customer Id not found"));
		
		if(existing!= null) {
			existing.setUname(user.getUname());
			existing.setUemail(user.getUemail());
			existing.setUaddress(user.getUaddress());
			return userrepo.save(existing);
		}
		return null;
	}
	
	//Delete
	public String delete(int id) {
		if(userrepo.existsById(id)) {
			userrepo.deleteById(id);
			return "User Deleted";
		}
		return "User not found";
	}
	
	//Single Fetch
	public User singlefetch(int id) {
		return userrepo.findById(id).orElseThrow(()->new RuntimeException("User not Exist"));
	}
	
	//All Fetch
	public List<User> allfetch(){
		List<User> list = new ArrayList<>();
		userrepo.findAll().forEach(list::add);
		return list;
	}
	
}
