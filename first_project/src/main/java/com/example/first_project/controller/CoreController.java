package com.example.first_project.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.example.first_project.model.Camera;
import com.example.first_project.model.enums.Category;
import com.example.first_project.repository.CameraRepository;

@Controller
public class CoreController {

    private final CameraRepository cameraRepository;

    public CoreController(CameraRepository cameraRepository) {
        this.cameraRepository = cameraRepository;
    }

    @GetMapping("/home")
    public String index(Model model, Authentication auth) {
        model.addAttribute("camera", cameraRepository.findByCategory(Category.DSLR));

        if (auth != null && auth.isAuthenticated()) {
            model.addAttribute("username", auth.getName());
        }

        return "index";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }

    @GetMapping("/product")
    public String product() {
        return "/product";
    }

    // ================= CAMERA CATEGORIES ================

    @GetMapping("/dslr")
    public String dslrCategory(Model model) {
        model.addAttribute("cameras", cameraRepository.findByCategory(Category.DSLR));
        return "category_dslr";
    }

    @GetMapping("/cart")
    public String cart() {
        return "/cart";
    }

    @GetMapping("/drones")
    public String dronesCategory(Model model) {
        model.addAttribute("cameras", cameraRepository.findByCategory(Category.DRONES));
        return "categories/drones";
    }


    @GetMapping("/action")
    public String actionCategory(Model model) {
        model.addAttribute("cameras", cameraRepository.findByCategory(Category.ACTION));
        return "categories/action";
    }

    // =========== Image Handler =========

    // @GetMapping("/image/{id}")
    // @ResponseBody
    // public ResponseEntity<byte[]> getImage(@PathVariable Long id) {
    //     Camera camera = cameraRepository.findById(id)
    //             .orElseThrow(() -> new RuntimeException("Camera not found"));

    //     if (camera.getCameraImage() == null || camera.getCameraImage().length == 0) {
    //         throw new RuntimeException("No image available for this camera");
    //     }

    //     // Assume JPEG; use MediaType.IMAGE_PNG if your images are PNG
    //     return ResponseEntity.ok()
    //             .contentType(MediaType.IMAGE_JPEG)
    //             .body(camera.getCameraImage());
    // }

    // =========== Camera Details Page =========

    @GetMapping("/camera/{id}")
    public String cameraDetails(@PathVariable long id, Model model) {
        Camera camera = cameraRepository.findById(id).orElseThrow();
        model.addAttribute("camera", camera);
        return "details_camera";
    }
}
