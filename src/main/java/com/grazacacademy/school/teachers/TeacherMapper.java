package com.grazacacademy.school.teachers;

import com.grazacacademy.school.teachers.dto.CreateTeacherRequestDto;
import com.grazacacademy.school.teachers.dto.CreateTeacherResponseDto;
import com.grazacacademy.school.teachers.dto.TeacherLoginResponseDto;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class TeacherMapper {
    public CreateTeacherResponseDto toCreateTeacherResponseDto(Teacher teacher) {
        return CreateTeacherResponseDto.builder()
                .name(teacher.getName())
                .email(teacher.getEmail())
                .role(teacher.getRole())
                .tagNumber(teacher.getTagNumber())
                .age(teacher.getAge())
                // .createdAt(teacher.getCreatedDate())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    public TeacherLoginResponseDto toTeacherLoginDto(Teacher teacher) {
        return TeacherLoginResponseDto.builder()
                .name(teacher.getName())
                .role(teacher.getRole())
                .tagNumber(teacher.getTagNumber())
                .age(teacher.getAge())
                .build();
    }

    public Teacher toTeacher(CreateTeacherRequestDto createTeacherRequestDto) {
        return Teacher.builder()
                .name(createTeacherRequestDto.getName())
                .email(createTeacherRequestDto.getEmail())
                .tagNumber(createTeacherRequestDto.getTagNumber())
                .role(createTeacherRequestDto.getRole())
                .age(createTeacherRequestDto.getAge())
                .password(createTeacherRequestDto.getPassword())
                .createdDate(LocalDateTime.now())
                .build();
    }
}
