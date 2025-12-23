package com.example.first_project.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.first_project.model.Order;
import com.example.first_project.model.User;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUserOrderByOrderAtDesc(User user);
}