package org.example.student_management_system.mappers;

import org.example.student_management_system.dtos.requestdto.CourseRequest;
import org.example.student_management_system.dtos.responsedto.CourseResponse;
import org.example.student_management_system.dtos.responsedto.DepartmentResponse;
import org.example.student_management_system.model.Course;

public class CourseMapper {

    public static Course mapToCourse(CourseRequest courseRequest) {
        return Course.builder()
                .courseName(courseRequest.getCourseName())
                .build();
    }

    public static CourseResponse mapToCourseResponse(Course course) {
        DepartmentResponse departmentResponse = DepartmentMapper.mapToDepartmentResponse(course.getDepartment());
        return CourseResponse.builder()
                .id(course.getId())
                .courseName(course.getCourseName())
                .departmentResponse(departmentResponse)
                .build();
    }
}
