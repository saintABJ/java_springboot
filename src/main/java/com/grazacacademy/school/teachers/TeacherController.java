package com.grazacacademy.school.teachers;

import com.grazacacademy.school.exceptions.EntityNotFoundException;
import com.grazacacademy.school.teachers.dto.CreateTeacherRequestDto;
import com.grazacacademy.school.teachers.dto.CreateTeacherResponseDto;
import com.grazacacademy.school.teachers.dto.TeacherLoginDto;
import com.grazacacademy.school.teachers.dto.TeacherLoginResponseDto;
import com.grazacacademy.school.teachers.services.TeacherService;
import com.grazacacademy.school.utils.ResponseHandler;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;
    private final ResponseHandler responseHandler;

    /*@Autowired
    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }*/

    @PostMapping("/teacher/create")
    public ResponseEntity<Object> saveTeacher(@Valid @RequestBody CreateTeacherRequestDto request) {
        CreateTeacherResponseDto response = teacherService.save(request);
        //    ResponseHandler responseHandler = new ResponseHandler();
        return responseHandler.responseBuilder("Teacher Created Successfully", HttpStatus.CREATED, response);   /// response + header that a status 201
    }

    @GetMapping("/all-teachers")
    public ResponseEntity<Object> getAllTeachers() {
        var response = teacherService.findAllTeachers();
        //  return ResponseEntity.ok(teacherService.findAll());
        return responseHandler.responseBuilder("Teachers fetched Successfully", HttpStatus.OK, response);
    }

    @GetMapping("/teacher/{id}")
    public ResponseEntity<Object> getTeacherById(@PathVariable long id) {
        var response = teacherService.findById(id);
        if (response.isPresent()) {
            return responseHandler.responseBuilder("Teacher retrieved Successfully", HttpStatus.OK, response);
        } else throw new EntityNotFoundException("Teacher not found");
        // return ResponseEntity.ok(teacherService.findById(id));
    }

    @PatchMapping("/teacher/update/{id}")
    public ResponseEntity<Object> updateTeacher(@PathVariable long id, @Valid @RequestBody CreateTeacherRequestDto request) {
        CreateTeacherResponseDto updatedTeacher = teacherService.update(id, request);
        return responseHandler.responseBuilder("Teacher Updated Successfully", HttpStatus.OK, updatedTeacher);
    }

    @DeleteMapping("/teacher/delete/{id}")
    public ResponseEntity<Teacher> deleteTeacher(@PathVariable long id) {
        teacherService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/teacher/login")
    public ResponseEntity<Object> login(@Valid @RequestBody TeacherLoginDto request) {
        TeacherLoginResponseDto teacherLogin = teacherService.login(request);
        return responseHandler.responseBuilder("Teacher logged in successfully", HttpStatus.CREATED, teacherLogin);
    }
}
