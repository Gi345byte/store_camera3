package com.example.first_project.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.first_project.model.Camera;
import com.example.first_project.model.enums.Category;

public interface CameraRepository extends JpaRepository<Camera, Long> {
    List<Camera> findByCategory(Category category);
    List<Camera> findTop4ByOrderByIdDesc();
}
