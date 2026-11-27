package org.example.student_management_system.dtos.responsedto;

import lombok.*;
import org.example.student_management_system.model.Profile;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentResponse {

    private Long id;
    private String name;
    private Profile profile;
    private DepartmentResponse departmentResponse;
}
