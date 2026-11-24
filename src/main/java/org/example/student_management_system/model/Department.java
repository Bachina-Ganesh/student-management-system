package org.example.student_management_system.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "departments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String departmentName;

    @OneToMany(cascade =  {CascadeType.REMOVE}, mappedBy = "department")
    private List<Student> students;
    @OneToMany(cascade = {CascadeType.REMOVE}, mappedBy = "department")
    private List<Course> courses;
}
