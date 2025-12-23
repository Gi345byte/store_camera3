package com.example.first_project.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.first_project.model.Cart;
import com.example.first_project.repository.CartRepository;
import com.example.first_project.repository.CameraRepository;
import com.example.first_project.repository.UserRepository;

@Controller

@RequestMapping("/admin/cart")
public class CartController {

    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final CameraRepository CameraRepository;

    public CartController(CartRepository cartRepository, UserRepository userRepository, CameraRepository CameraRepository) {
        this.cartRepository = cartRepository;
        this.userRepository = userRepository;
        this.CameraRepository = CameraRepository;
    }

    @GetMapping
    public String listCart(Model model) {
        model.addAttribute("cartItems", cartRepository.findAll());
        return "/admin/cart/view_list";
    }

   


    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("cart", new Cart());
        model.addAttribute("user", userRepository.findAll());
        model.addAttribute("camera", CameraRepository.findAll());
        return "/admin/cart/add_list";
    }

    @PostMapping("/add")
    public String addCart(@ModelAttribute Cart cart) {
        cartRepository.save(cart);
        return "redirect:/admin/cart";
    }

    @GetMapping("/delete/{id}")
    public String deleteCartItem(@PathVariable Long id) {
        cartRepository.deleteById(id);
        return "redirect:/admin/cart";
    }

   
}