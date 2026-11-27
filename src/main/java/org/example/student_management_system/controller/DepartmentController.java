package org.example.student_management_system.controller;

import lombok.RequiredArgsConstructor;
import org.example.student_management_system.dtos.requestdto.DepartmentRequest;
import org.example.student_management_system.dtos.responsedto.DepartmentResponse;
import org.example.student_management_system.service.DepartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<DepartmentResponse> createDepartment(@RequestBody DepartmentRequest departmentRequest) {
        DepartmentResponse departmentResponse = this.departmentService.createDepartment(departmentRequest);
        return new ResponseEntity<>(departmentResponse, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentResponse> getDepartment(@PathVariable Long id) {
        DepartmentResponse departmentResponse = this.departmentService.getDepartment(id);
        return new ResponseEntity<>(departmentResponse, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDepartment(@PathVariable Long id) {
        String response = this.departmentService.deleteDepartment(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
