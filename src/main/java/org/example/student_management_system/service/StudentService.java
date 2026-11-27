package org.example.student_management_system.service;

import lombok.RequiredArgsConstructor;
import org.example.student_management_system.dtos.requestdto.StudentRequest;
import org.example.student_management_system.dtos.responsedto.StudentResponse;
import org.example.student_management_system.exceptions.ResourceNotFoundException;
import org.example.student_management_system.mappers.StudentMapper;
import org.example.student_management_system.model.Department;
import org.example.student_management_system.model.Student;
import org.example.student_management_system.repository.DepartmentRepository;
import org.example.student_management_system.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;

    public StudentResponse createStudent(StudentRequest studentRequest, Long deptId) {
        Department department = departmentRepository.findById(deptId).orElseThrow(() -> new ResourceNotFoundException("Department not found wit an id : "+deptId));

        Student student = StudentMapper.mapToStudent(studentRequest);
        student.setDepartment(department);

        Student createdStudent = studentRepository.save(student);
        return  StudentMapper.mapToStudentResponse(createdStudent);
    }

    public StudentResponse getStudentById(Long id){
        Student student = this.studentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found with an id : "+id));
        return  StudentMapper.mapToStudentResponse(student);
    }

    public String deleteStudentById(Long id){
        Student student = this.studentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found with an id : "+id));
        this.studentRepository.delete(student);
        return "Deleted student with id "+id+" successfully";
    }

}
