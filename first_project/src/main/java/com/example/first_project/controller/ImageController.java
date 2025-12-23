// package com.example.first_project.controller;

// import com.example.first_project.model.Camera;
// import com.example.first_project.repository.CameraRepository;
// import org.springframework.http.HttpHeaders;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// @RestController
// public class ImageController {

//     private final CameraRepository cameraRepository;

//     public ImageController(CameraRepository cameraRepository) {
//         this.cameraRepository = cameraRepository;
//     }

//     // Public image endpoint for user pages
//     @GetMapping(value = "/image/{id}", produces = MediaType.IMAGE_JPEG_VALUE)
//     public ResponseEntity<byte[]> getPublicImage(@PathVariable Long id) {

//         Camera camera = cameraRepository.findById(id).orElse(null);

//         if (camera == null || camera.getCameraImage() == null || camera.getCameraImage().length == 0) {
//             return ResponseEntity.notFound().build();
//         }

//         return ResponseEntity
//                 .ok()
//                 .header(HttpHeaders.CONTENT_TYPE, "image/jpeg")
//                 .body(camera.getCameraImage());
//     }
// }
