package com.grazacacademy.school.teachers;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

// DAL - Database access Layer
@Repository // optional
public interface TeacherRepository extends JpaRepository<Teacher, Long> {

    Optional<Teacher> findByEmailIgnoreCase(String email);

    Optional<Teacher> findByPasswordIgnoreCase(String password);

}
