package com.example.first_project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.first_project.model.Camera;
import com.example.first_project.model.enums.Category;
import com.example.first_project.repository.CameraRepository;

import org.springframework.ui.Model;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    @Autowired
    private CameraRepository cameraRepository;

    @GetMapping("/drones")
    public String drone(Model model) {
         List<Camera> cameras = cameraRepository.findByCategory(Category.DRONES); // or filter by Category.DSLR
        model.addAttribute("cameras", cameras);
        return "/categories/drones";
    }

    @GetMapping("/dslr")
    public String dslr(Model model) {
        List<Camera> cameras = cameraRepository.findByCategory(Category.DSLR); // or filter by Category.DSLR
        model.addAttribute("cameras", cameras);
        return "/categories/dslr";
    }

    

    

    @GetMapping("actioncamera")
    public String actioncamera(Model model) {
         List<Camera> cameras = cameraRepository.findByCategory(Category.ACTION);
         model.addAttribute("cameras", cameras);
        return "/categories/actioncamera";
    }

   

    @GetMapping("insta_360")
    public String insta(Model model) {
        List<Camera> cameras = cameraRepository.findByCategory(Category.INSTA);
         model.addAttribute("cameras", cameras);
        return "/categories/insta_360";
    }

}
