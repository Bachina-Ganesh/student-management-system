package org.example.student_management_system.dtos.responsedto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExceptionResponse {
    private String message;
    private String path;
    private int statusCode;
    private LocalDateTime timestamp;
}
