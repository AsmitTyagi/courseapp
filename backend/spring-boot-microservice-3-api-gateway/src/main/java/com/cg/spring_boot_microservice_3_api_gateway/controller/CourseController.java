package com.cg.spring_boot_microservice_3_api_gateway.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.cg.spring_boot_microservice_3_api_gateway.exception.ResourceNotFoundException;
import com.cg.spring_boot_microservice_3_api_gateway.request.CourseServiceRequest;

@RestController
@RequestMapping("gateway/course")
public class CourseController {
    @Autowired
    private CourseServiceRequest courseServiceRequest;

    @PostMapping("/add")
    public ResponseEntity<?> saveCourse(
            @RequestParam("title") String title,
            @RequestParam("subtitle") String subtitle,
            @RequestParam("price") Double price,
            @RequestParam("thumbnail") MultipartFile thumbnail) {
        return new ResponseEntity<>(courseServiceRequest.saveCourse(title, subtitle, price, thumbnail), HttpStatus.CREATED);
    }
    
    @PutMapping("/{courseId}")
    public ResponseEntity<?> updateCourse(
            @PathVariable Long courseId,
            @RequestParam("title") String title,
            @RequestParam("subtitle") String subtitle,
            @RequestParam("price") Double price,
            @RequestParam(value = "thumbnail", required = false) MultipartFile thumbnail) {
        return ResponseEntity.ok(courseServiceRequest.updateCourse(courseId, title, subtitle, price, thumbnail));
    }

    @DeleteMapping("{courseId}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long courseId) {
        try {
            courseServiceRequest.deleteCourse(courseId);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception ex) {
            throw new ResourceNotFoundException("Course with ID " + courseId + " not found.");
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllCourses() {
        return ResponseEntity.ok(courseServiceRequest.getAllCourses());
    }
}