package com.grazacacademy.school.teachers.services;

import com.grazacacademy.school.teachers.dto.CreateTeacherRequestDto;
import com.grazacacademy.school.teachers.dto.CreateTeacherResponseDto;
import com.grazacacademy.school.teachers.dto.TeacherLoginDto;
import com.grazacacademy.school.teachers.dto.TeacherLoginResponseDto;

import java.util.List;
import java.util.Optional;

public interface TeacherService {

    // show me what to do and not how do it
    // Response(Outgoing) ===========  Request(incoming)
    CreateTeacherResponseDto save(CreateTeacherRequestDto request);

    TeacherLoginResponseDto login(TeacherLoginDto request);

    // find all teachers
    List<CreateTeacherResponseDto> findAllTeachers();

    // find teacher by ID
    Optional<CreateTeacherResponseDto> findById(Long id);

    // update teacher but find id first
    CreateTeacherResponseDto update(Long id, CreateTeacherRequestDto request);

    // delete teacher
    void delete(long id);

}

