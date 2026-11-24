package org.example.student_management_system.service;

import lombok.RequiredArgsConstructor;
import org.example.student_management_system.repository.CourseRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;


}
