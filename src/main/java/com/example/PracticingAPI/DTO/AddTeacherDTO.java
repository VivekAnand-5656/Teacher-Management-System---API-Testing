package com.example.PracticingAPI.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.format.annotation.NumberFormat;

@Data
public class AddTeacherDTO {
    @NotBlank(message = "Name Required")
    private String name;
    @Email
    @NotBlank(message = "Email Required")
    private String email;
    @NotBlank(message = "Number Required")
    private String phone;
}
