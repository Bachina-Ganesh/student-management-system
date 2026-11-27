package org.example.student_management_system.mappers;

import org.example.student_management_system.dtos.requestdto.StudentRequest;
import org.example.student_management_system.dtos.responsedto.DepartmentResponse;
import org.example.student_management_system.dtos.responsedto.StudentResponse;
import org.example.student_management_system.model.Student;

public class StudentMapper {

    public static Student mapToStudent(StudentRequest studentRequest) {
        return Student.builder()
                .name(studentRequest.getName())
                .profile(studentRequest.getProfile())
                .build();
    }

    public static StudentResponse mapToStudentResponse(Student student) {

        DepartmentResponse departmentResponse = DepartmentMapper.mapToDepartmentResponse(student.getDepartment());

        return StudentResponse.builder()
                .id(student.getId())
                .name(student.getName())
                .profile(student.getProfile())
                .departmentResponse(departmentResponse)
                .build();
    }
}
