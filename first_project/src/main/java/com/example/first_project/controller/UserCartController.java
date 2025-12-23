package com.example.first_project.controller;

import com.example.first_project.model.Cart;
import com.example.first_project.model.Camera;
import com.example.first_project.model.User;
import com.example.first_project.repository.CartRepository;
import com.example.first_project.repository.CameraRepository;
import com.example.first_project.repository.UserRepository;


import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cart")
public class UserCartController {

    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final CameraRepository cameraRepository;

    public UserCartController(CartRepository cartRepository, UserRepository userRepository, CameraRepository cameraRepository) {
        this.cartRepository = cartRepository;
        this.userRepository = userRepository;
        this.cameraRepository = cameraRepository;
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam Long cameraId) {
        // 1. Get currently logged-in user
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        User user = userRepository.findByUsername(username).orElseThrow();

        // 2. Get pet
        Camera camera = cameraRepository.findById(cameraId).orElseThrow();

        // 3. Check if pet is already in cart
        Cart cartItem = cartRepository.findByUserAndCamera(user, camera)
                .orElseGet(() -> new Cart());

        cartItem.setUser(user);
        cartItem.setCamera(camera);
        cartItem.setQuantity(1);

        // 4. Save to cart
        cartRepository.save(cartItem);

        return "redirect:/cart/view"; // Redirect to cart page
    }


    @GetMapping("/view_cart")
    public String cartview(){
        return "view_cart";
    }

    @GetMapping("/view")
    public String viewCart(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        User user = userRepository.findByUsername(username).orElseThrow();

        model.addAttribute("cartItems", cartRepository.findByUser(user));
        return "view_cart";
    }

      @GetMapping("/delete/{id}")
    public String deleteCartItem(@PathVariable Long id) {
        cartRepository.deleteById(id);
        return "redirect:/cart/view";
    }

    // Increment quantity
    @GetMapping("/addQuantity/{id}")
    public String addQuantity(@PathVariable Long id) {
        Cart cartItem = cartRepository.findById(id).orElseThrow();
        cartItem.setQuantity(cartItem.getQuantity() + 1);
        cartRepository.save(cartItem);
        return "redirect:/cart/view";
    }

    // Decrement quantity
    @GetMapping("/deleteQuantity/{id}")
    public String deleteQuantity(@PathVariable Long id) {
        Cart cartItem = cartRepository.findById(id).orElseThrow();

        // Decrement but not less than 1
        int newQty = cartItem.getQuantity() - 1;
        if (newQty < 1) {
            // Optionally, remove item from cart if quantity is zero
            cartRepository.delete(cartItem);
        } else {
            cartItem.setQuantity(newQty);
            cartRepository.save(cartItem);
        }

        return "redirect:/cart/view";
    }
}