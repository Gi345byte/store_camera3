package com.example.first_project.controller;

import com.example.first_project.model.Order;
import com.example.first_project.repository.OrderRepository;
import com.example.first_project.repository.CameraRepository;
import com.example.first_project.repository.AddressRepository;
import com.example.first_project.repository.UserRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/order")
public class OrderController {

    private final OrderRepository orderRepository;
    private final CameraRepository cameraRepository;
    private final AddressRepository addressRepository;
    private final UserRepository userRepository;

    public OrderController(
            OrderRepository orderRepository,
            CameraRepository cameraRepository,
            AddressRepository addressRepository,
            UserRepository userRepository) {

        this.orderRepository = orderRepository;
        this.cameraRepository = cameraRepository;
        this.addressRepository = addressRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public String vieworder(Model model) {
        model.addAttribute("order", orderRepository.findAll());
        return "admin/order/view_order";
    }

    @GetMapping("/add_order")
    public String addOrderForm(Model model) {
        model.addAttribute("order", new Order());
        model.addAttribute("camera", cameraRepository.findAll());
        model.addAttribute("addresses", addressRepository.findAll());
        model.addAttribute("users", userRepository.findAll());
        return "admin/order/add_order";
    }

    @PostMapping("/add_order")
    public String addOrder(@ModelAttribute Order order) {
        orderRepository.save(order);
        return "redirect:/admin/order";
    }

    @GetMapping("/update/{id}")
    public String updateOrderForm(@PathVariable Long id, Model model) {

        Order order = orderRepository.findById(id).orElse(new Order());

        model.addAttribute("order", order);
        model.addAttribute("camera", cameraRepository.findAll());
        model.addAttribute("addresses", addressRepository.findAll());
        model.addAttribute("users", userRepository.findAll());

        return "admin/order/update_order";
    }

    @PostMapping("/update")
    public String updateOrder(@ModelAttribute Order order) {
        orderRepository.save(order);
        return "redirect:/admin/order";
    }

    @GetMapping("/delete/{id}")
    public String deleteOrder(@PathVariable Long id) {
        orderRepository.deleteById(id);
        return "redirect:/admin/order";
    }
}
