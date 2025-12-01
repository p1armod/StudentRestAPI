package org.example.controller;

import org.example.dto.StudentDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
    @GetMapping("/student")
    public StudentDTO getStudent(){
        return new StudentDTO(1L,"Hello","hello@gmail.com");
    }
}
