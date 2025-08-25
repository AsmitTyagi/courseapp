package com.cg.spring_boot_microservice_3_api_gateway.request;

import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@FeignClient(value = "course-service", path = "/api/course", configuration = FeignConfiguration.class)
public interface CourseServiceRequest {

    @PostMapping(value = "/add", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    Object saveCourse(
            @RequestPart("title") String title,
            @RequestPart("subtitle") String subtitle,
            @RequestPart("price") Double price,
            @RequestPart("thumbnail") MultipartFile thumbnail);
            
    @PutMapping(value = "/{courseId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    Object updateCourse(
            @PathVariable("courseId") Long courseId,
            @RequestPart("title") String title,
            @RequestPart("subtitle") String subtitle,
            @RequestPart("price") Double price,
            @RequestPart(value = "thumbnail", required = false) MultipartFile thumbnail);

    @DeleteMapping("{courseId}")
    void deleteCourse(@PathVariable("courseId") Long courseId);

    @GetMapping
    List<Object> getAllCourses();
}