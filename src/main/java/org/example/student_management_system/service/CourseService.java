package org.example.student_management_system.service;

import lombok.RequiredArgsConstructor;
import org.example.student_management_system.dtos.requestdto.CourseRequest;
import org.example.student_management_system.dtos.responsedto.CourseResponse;
import org.example.student_management_system.exceptions.ResourceNotFoundException;
import org.example.student_management_system.mappers.CourseMapper;
import org.example.student_management_system.model.Course;
import org.example.student_management_system.model.Department;
import org.example.student_management_system.repository.CourseRepository;
import org.example.student_management_system.repository.DepartmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final DepartmentRepository departmentRepository;

    @Transactional
    public CourseResponse createCourse(CourseRequest courseRequest, Long deptId) {
        Department department = departmentRepository.findById(deptId).orElseThrow(() -> new ResourceNotFoundException("Department not found with and id : " + deptId));
        Course course = CourseMapper.mapToCourse(courseRequest);
        course.setDepartment(department);
        Course createdCourse = courseRepository.save(course);
        return CourseMapper.mapToCourseResponse(createdCourse);
    }

    @Transactional(readOnly = true)
    public CourseResponse getCourseById(Long id) {
        Course course = this.courseRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Course not found with id : " + id));
        return CourseMapper.mapToCourseResponse(course);
    }

    @Transactional
    public String deleteCourseById(Long id) {
        boolean exists = this.courseRepository.existsById(id);
        if (!exists) {
            throw new ResourceNotFoundException("Course not found with id : " + id);
        }
        this.courseRepository.deleteById(id);
        return "Course deleted with an id : "+id;
    }
}
