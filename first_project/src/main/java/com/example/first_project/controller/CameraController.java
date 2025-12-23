package com.example.first_project.controller;

import com.example.first_project.model.Camera;
import com.example.first_project.model.enums.Category;
import com.example.first_project.repository.CameraRepository;

import java.io.IOException;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

@Controller
@RequestMapping("/admin/cameras") //  cameras
public class CameraController {

    private final CameraRepository cameraRepository;

    public CameraController(CameraRepository cameraRepository) {
        this.cameraRepository = cameraRepository;
    }

    @GetMapping
    public String viewCameras(Model model) {
        model.addAttribute("cameras", cameraRepository.findAll());
        return "admin/camera/view_camera";
    }

    @GetMapping("/add")
    public String addCameraForm(Model model) {
        model.addAttribute("camera", new Camera());
        model.addAttribute("categories", Category.values());
        return "admin/camera/add_camera";
    }

    @PostMapping("/add")
    public String addCamera(@ModelAttribute Camera camera,
            @RequestParam("imageFile") MultipartFile imageFile) throws IOException {

        if (!imageFile.isEmpty()) {
            camera.setCameraImage(imageFile.getBytes()); // assuming field name is petImage
        }

        cameraRepository.save(camera);
        return "redirect:/admin/cameras";
    }

    @GetMapping("/update/{id}")
    public String updateCameraForm(@PathVariable Long id, Model model) {
        Camera camera = cameraRepository.findById(id).orElse(new Camera());
        model.addAttribute("camera", camera);
        model.addAttribute("categories", Category.values());
        return "admin/camera/update_camera";
    }

    @PostMapping("/update")
    public String updateCamera(@ModelAttribute Camera camera,
            @RequestParam("imageFile") MultipartFile imageFile) throws IOException {

        if (!imageFile.isEmpty()) {
            camera.setCameraImage(imageFile.getBytes());
        }

        cameraRepository.save(camera);
        return "redirect:/admin/cameras";
    }

    @GetMapping("/delete/{id}")
    public String deleteCamera(@PathVariable Long id) {
        cameraRepository.deleteById(id);
        return "redirect:/admin/cameras";
    }

    @GetMapping(value = "/image/{id}", produces = MediaType.IMAGE_JPEG_VALUE)
    public ResponseEntity<byte[]> getImage(@PathVariable Long id) {
        Camera camera = cameraRepository.findById(id).orElse(null);

        if (camera == null || camera.getCameraImage() == null || camera.getCameraImage().length == 0) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity
                .ok()
                .header(HttpHeaders.CONTENT_TYPE, "image/jpeg")
                .body(camera.getCameraImage());
    }

    // View Details of a Camera
    @GetMapping("/details/{id}")
    public String viewCameraDetails(@PathVariable Long id, Model model) {
        // Find camera by ID, or throw exception if not found
        Camera camera = cameraRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid camera Id: " + id));

        // Add the camera to the model
        model.addAttribute("camera", camera);

        // Return the Thymeleaf template for camera details
        return "admin/camera/details_camera"; // create this template
    }

}
