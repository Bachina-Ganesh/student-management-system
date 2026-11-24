package org.example.student_management_system.controller;

import lombok.RequiredArgsConstructor;
import org.example.student_management_system.dtos.requestdto.CourseRequest;
import org.example.student_management_system.model.Course;
import org.example.student_management_system.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

//    @PostMapping
//    public ResponseEntity<Course> createCourse(@RequestBody CourseRequest courseRequest) {
//
//    }
}
