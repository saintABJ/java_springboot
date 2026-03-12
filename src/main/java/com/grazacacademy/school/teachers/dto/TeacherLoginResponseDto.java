package com.grazacacademy.school.teachers.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TeacherLoginResponseDto {
    private String name;
    private Long tagNumber;
    private String role;
    private Long age;
}
