package com.grazacacademy.school.teachers.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateTeacherResponseDto {
    private String name;
    private String email;
    private String role;
    private Long tagNumber;
    private Long age;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
