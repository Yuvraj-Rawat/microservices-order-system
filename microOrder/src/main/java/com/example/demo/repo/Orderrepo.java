package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.modal.Order;

@Repository
public interface Orderrepo extends JpaRepository<Order, Integer> {

}
