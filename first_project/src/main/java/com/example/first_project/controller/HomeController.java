package com.example.first_project.controller;

import com.example.first_project.model.Camera;
import com.example.first_project.repository.CameraRepository;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final CameraRepository cameraRepository;

    public HomeController(CameraRepository cameraRepository) {
        this.cameraRepository = cameraRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("carouselcameras", cameraRepository.findAll());
        model.addAttribute("cameras", cameraRepository.findTop4ByOrderByIdDesc());
        return "index"; // your homepage template
    }

    @GetMapping("/cameras")
    public String showCameras(Model model) {
        List<Camera> cameras = cameraRepository.findAll();
        System.out.println("Number of cameras found: " + cameras.size());
        model.addAttribute("cameras", cameras);
        return "cameras"; // your Thymeleaf template name
    }

    // @Controller
    // @RequestMapping("/cameras")
    // public class UserCameraController {

    // private final CameraRepository cameraRepository;

    // public UserCameraController(CameraRepository cameraRepository) {
    // this.cameraRepository = cameraRepository;
    // }

    // // Show all cameras or filter by category
    // @GetMapping
    // public String showCameras(@RequestParam(value = "category", required = false)
    // String categoryName,
    // Model model) {
    // List<Camera> cameras;

    // if (categoryName != null && !categoryName.isEmpty()) {
    // // Filter cameras by category
    // Category category;
    // try {
    // category = Category.valueOf(categoryName.toUpperCase());
    // } catch (IllegalArgumentException e) {
    // category = null;
    // }

    // if (category != null) {
    // cameras = cameraRepository.findByCategory(category);
    // } else {
    // cameras = cameraRepository.findAll();
    // }
    // } else {
    // cameras = cameraRepository.findAll();
    // }

    // model.addAttribute("cameras", cameras);
    // model.addAttribute("categoryName", categoryName != null ? categoryName :
    // "All");
    // model.addAttribute("categoryBanner", categoryName.toLowerCase() +
    // "-banner.jpg"); // optional
    // return "category/dslr";
    // }

    // @GetMapping(value = "/image/{id}", produces = MediaType.IMAGE_JPEG_VALUE)
    // public ResponseEntity<byte[]> getImage(@PathVariable Long id) {
    // Camera camera = cameraRepository.findById(id).orElse(null);

    // if (camera == null || camera.getCameraImage() == null ||
    // camera.getCameraImage().length == 0) {
    // return ResponseEntity.notFound().build();
    // }

    // return ResponseEntity.ok()
    // .header(HttpHeaders.CONTENT_TYPE, "image/jpeg")
    // .body(camera.getCameraImage());
    // }

}
