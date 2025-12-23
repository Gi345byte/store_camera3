package com.example.first_project.repository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.first_project.model.Camera;
import com.example.first_project.model.Cart;
import com.example.first_project.model.User;

public interface CartRepository extends JpaRepository<Cart, Long> {
    List<Cart> findByUser(User user);

    Optional<Cart> findByUserAndCamera(User user, Camera camera);
}