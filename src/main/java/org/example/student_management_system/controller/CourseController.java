package org.example.student_management_system.controller;

import lombok.RequiredArgsConstructor;
import org.example.student_management_system.dtos.requestdto.CourseRequest;
import org.example.student_management_system.dtos.responsedto.CourseResponse;
import org.example.student_management_system.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @PostMapping
    public ResponseEntity<CourseResponse> createCourse(@RequestBody CourseRequest courseRequest, @RequestParam Long deptId) {
        CourseResponse courseResponse = this.courseService.createCourse(courseRequest, deptId);
        return new ResponseEntity<>(courseResponse, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseResponse> getCourse(@PathVariable Long id) {
        CourseResponse courseResponse = this.courseService.getCourseById(id);
        return new ResponseEntity<>(courseResponse, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable Long id) {
        String response = this.courseService.deleteCourseById(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
