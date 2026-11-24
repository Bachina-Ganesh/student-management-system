package org.example.student_management_system.dtos.responsedto;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseResponse {
    private Long id;
    private String courseName;
    private DepartmentResponse departmentResponse;
}
