package org.example.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddStudentDTO {
    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 50,message = "Name should be between 3 and 50 characters")
    private String name;
    @Email
    @NotBlank(message = "Email is Required")
    private String email;
}