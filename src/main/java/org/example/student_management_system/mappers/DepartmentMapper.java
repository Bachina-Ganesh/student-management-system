package org.example.student_management_system.mappers;

import org.example.student_management_system.dtos.requestdto.DepartmentRequest;
import org.example.student_management_system.dtos.responsedto.DepartmentResponse;
import org.example.student_management_system.model.Department;

public class DepartmentMapper {

    public static Department mapToDepartment(DepartmentRequest departmentRequest) {
        return Department.builder()
                .departmentName(departmentRequest.getDepartmentName())
                .build();
    }

    public static DepartmentResponse mapToDepartmentResponse(Department department) {
        return DepartmentResponse.builder()
                .id(department.getId())
                .departmentName(department.getDepartmentName())
                .build();
    }
}
