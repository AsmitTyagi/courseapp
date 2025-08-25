package com.cg.springbootmicroservice1course.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import com.cg.springbootmicroservice1course.model.Course;
import com.cg.springbootmicroservice1course.service.CourseService;

@RestController
@RequestMapping("api/course")
@Tag(name = "Course", description = "Course management APIs")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @Operation(summary = "Add a new course")
    @PostMapping(value = "/add", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> saveCourse(
            @RequestParam String title, @RequestParam String subtitle, @RequestParam Double price, @RequestParam("thumbnail") MultipartFile thumbnail) {
        try {
            return new ResponseEntity<>(courseService.saveCourse(title, subtitle, price, thumbnail), HttpStatus.CREATED);
        } catch (IOException e) {
            return new ResponseEntity<>("Failed to upload thumbnail", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @Operation(summary = "Update a course")
    @PutMapping(value = "/{courseId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> updateCourse(
            @PathVariable Long courseId,
            @RequestParam String title, @RequestParam String subtitle, @RequestParam Double price,
            @RequestParam(required = false) MultipartFile thumbnail) {
        try {
            return ResponseEntity.ok(courseService.updateCourse(courseId, title, subtitle, price, thumbnail));
        } catch (IOException e) {
            return new ResponseEntity<>("Failed to upload thumbnail", HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @Operation(summary = "Delete a course")
    @DeleteMapping("{courseId}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long courseId) {
        courseService.deleteCourse(courseId);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @Operation(summary = "Get all courses")
    @GetMapping
    public ResponseEntity<?> getAllCourses() {
        return ResponseEntity.ok(courseService.findAllCourses());
    }
}