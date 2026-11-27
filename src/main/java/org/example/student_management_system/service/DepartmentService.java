package org.example.student_management_system.service;

import lombok.RequiredArgsConstructor;
import org.example.student_management_system.dtos.requestdto.DepartmentRequest;
import org.example.student_management_system.dtos.responsedto.DepartmentResponse;
import org.example.student_management_system.exceptions.ResourceNotFoundException;
import org.example.student_management_system.mappers.DepartmentMapper;
import org.example.student_management_system.model.Department;
import org.example.student_management_system.repository.DepartmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Transactional
    public DepartmentResponse createDepartment(DepartmentRequest departmentRequest) {
        Department department = DepartmentMapper.mapToDepartment(departmentRequest);
        Department createdDepartment = departmentRepository.save(department);
        return DepartmentMapper.mapToDepartmentResponse(createdDepartment);
    }

    @Transactional(readOnly = true)
    public DepartmentResponse getDepartment(Long id) {
        Department department = departmentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Department not found with an id : "+id));
        return DepartmentMapper.mapToDepartmentResponse(department);
    }

    @Transactional
    public String deleteDepartment(Long id) {
        boolean exists = departmentRepository.existsById(id);
        if (!exists) {
            throw new ResourceNotFoundException("Department not found with an id : "+id);
        }
        departmentRepository.deleteById(id);
        return "Department has been deleted with an id : "+id;
    }
}
