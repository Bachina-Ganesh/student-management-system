package org.example.student_management_system.controller;

import lombok.RequiredArgsConstructor;
import org.example.student_management_system.dtos.requestdto.StudentRequest;
import org.example.student_management_system.dtos.responsedto.StudentResponse;
import org.example.student_management_system.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<StudentResponse> createStudent(@RequestBody StudentRequest studentRequest, @RequestParam Long deptId) {
        StudentResponse studentResponse = this.studentService.createStudent(studentRequest, deptId);
        return new ResponseEntity<>(studentResponse, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getStudent(@PathVariable Long id){
        StudentResponse studentResponse = this.studentService.getStudentById(id);
        return new ResponseEntity<>(studentResponse, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        String response = this.studentService.deleteStudentById(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
