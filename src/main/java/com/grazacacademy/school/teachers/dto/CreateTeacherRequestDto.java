package com.grazacacademy.school.teachers.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

// Data Access Object
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateTeacherRequestDto {

    // constraint we
    @NotBlank(message = "name cannot be blank")
    @Size(min = 2, max = 25, message = "name too short")
    String name;

//    @NotNull(message = "Price cannot be null")
//    @Positive(message = "Price must be positive")
//    Double price;

    @NotNull(message = "tag Number is required")
    Long tagNumber;

    @Email(message = "Invalid email format")
    String email;

    @Min(value = 20, message = "Teacher must be 20 years and above")
    Long age;

    String role;

    @NotBlank(message = "password cannot be blank")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[^a-zA-Z0-9]).*")
    private String password;

    private LocalDateTime createdAt;

}

