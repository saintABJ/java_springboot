package com.grazacacademy.school.teachers.services;

import com.grazacacademy.school.exceptions.ConflictException;
import com.grazacacademy.school.exceptions.EntityNotFoundException;
import com.grazacacademy.school.teachers.Teacher;
import com.grazacacademy.school.teachers.TeacherMapper;
import com.grazacacademy.school.teachers.TeacherRepository;
import com.grazacacademy.school.teachers.dto.CreateTeacherRequestDto;
import com.grazacacademy.school.teachers.dto.CreateTeacherResponseDto;
import com.grazacacademy.school.teachers.dto.TeacherLoginDto;
import com.grazacacademy.school.teachers.dto.TeacherLoginResponseDto;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TeacherServiceImpl implements TeacherService {

    // inject our repository here
    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;

    /*@Autowired // ---> Omit if using the @RequiredArgsConstructor
    public TeacherServiceImpl(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }*/


    @Override
    public CreateTeacherResponseDto save(CreateTeacherRequestDto request) {

        final Logger logger = LoggerFactory.getLogger(CreateTeacherRequestDto.class);

        // Check if a teacher with the same email already exists in the database (ignoring case sensitivity)
        Optional<Teacher> teacherCheck = teacherRepository.findByEmailIgnoreCase(request.getEmail());
        if (teacherCheck.isPresent()) {
            throw new ConflictException("Teacher with email " + request.getEmail() + " already exists.");
        }

        //1. convert request dto(client inside or server outside) to entity(db)
        Teacher teacherEntity = teacherMapper.toTeacher(request);

        //2.  commit to db  or save or persist to db
        Teacher savedTeacher = teacherRepository.save(teacherEntity);
        logger.info("Teacher saved successfully");


        // 3. convert our entity back to dto (i.e responseDto)
        return teacherMapper.toCreateTeacherResponseDto(savedTeacher); // use teacherMapper instead of building everytime
    }

/*    @Override
    public TeacherLoginResponseDto login(TeacherLoginDto request) {

        //   Optional<Teacher> teacherCheck = teacherRepository.findByEmailIgnoreCase(request.getEmail());
        if (teacherRepository.findByEmailIgnoreCase(request.getEmail()).isEmpty() || teacherRepository.findByPasswordIgnoreCase(request.getPassword()).isEmpty()) {
            throw new EntityNotFoundException("Invalid Credentials");
        }

        TeacherLoginResponseDto loginResponseDto;
        Optional<Teacher> teacherEntity = teacherRepository.findByEmailIgnoreCase(request.getEmail());
        loginResponseDto = teacherEntity.stream().map(teacher -> TeacherLoginResponseDto.builder()
                .name(teacher.getName())
                .tagNumber(teacher.getTagNumber())
                .role(teacher.getRole())
                .age(teacher.getAge())
                .build()).findFirst().get();
        return loginResponseDto;
    }*/

    @Override
    public TeacherLoginResponseDto login(TeacherLoginDto request) {

        /*Optional<Teacher> teacherOptional =
                teacherRepository.findByEmailIgnoreCase(request.getEmail());*/

        // Check if teacher exists
        /*if (teacherOptional.isEmpty()) {
            throw new EntityNotFoundException("Invalid Credentials");
        }*/

        //Teacher teacher = teacherOptional.get(); // safe here
        //Best practice --- (no .get at all)
        Teacher teacher = teacherRepository
                .findByEmailIgnoreCase(request.getEmail())
                .orElseThrow(() -> new EntityNotFoundException("Invalid Credentials"));

        // Check password
        if (!teacher.getPassword().equalsIgnoreCase(request.getPassword())) {
            throw new EntityNotFoundException("Invalid Credentials");
        }

        // Build response
        return teacherMapper.toTeacherLoginDto(teacher);
    }

    @Override
    public List<CreateTeacherResponseDto> findAllTeachers() {
        if (teacherRepository.count() == 0) {
            //    System.out.println("No teacher registered in the database");
            throw new EntityNotFoundException("No teacher registered in the database.");
        }

        List<Teacher> allTeachers = teacherRepository.findAll();
        //return allTeachers.stream().map(t ->teacherMapper.toTeacherResponseDto(t)).collect(Collectors.toList());
        return allTeachers.stream().map(teacherMapper::toCreateTeacherResponseDto).collect(Collectors.toList());
    }

    /*@Override
    public Teacher findById(Long id) {
        return teacherRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Teacher not found"));
    }*/
    @Override
    public Optional<CreateTeacherResponseDto> findById(Long id) {
        Optional<Teacher> teacherOptional = teacherRepository.findById(id);
        return teacherOptional.map(teacherMapper::toCreateTeacherResponseDto);
    }

    @Override
    public CreateTeacherResponseDto update(Long id, CreateTeacherRequestDto request) {

        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Teacher not found"));

        teacher.setName(request.getName());
        teacher.setEmail(request.getEmail());
        teacher.setTagNumber(request.getTagNumber());
        teacher.setPassword(request.getPassword());
        teacher.setAge(request.getAge());
        teacher.setRole(request.getRole());
        teacher.setUpdatedDate(request.getCreatedAt());

        Teacher updatedTeacher = teacherRepository.save(teacher);

        return teacherMapper.toCreateTeacherResponseDto(updatedTeacher);
    }

    @Override
    public void delete(long id) {
        if (teacherRepository.existsById(id)) {
            teacherRepository.deleteById(id);
        }
    }
}
