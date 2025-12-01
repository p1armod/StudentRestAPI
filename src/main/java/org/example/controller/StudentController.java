package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.AddStudentDTO;
import org.example.dto.StudentDTO;
import org.example.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/students")
    public List<StudentDTO> getStudents(){
        return studentService.getAllStudents();
    }

    @PostMapping("/students")
    public StudentDTO saveStudent(@RequestBody AddStudentDTO studentDTO){
        return studentService.saveStudent(studentDTO);
    }

    @DeleteMapping("/students/{id}")
    public StudentDTO deleteStudent(@PathVariable Long id){
        return studentService.deleteStudent(id);
    }

    @PutMapping("/students/{id}")
    public StudentDTO updateStudent(@PathVariable Long id, @RequestBody AddStudentDTO studentDTO){
        return studentService.updateStudent(id,studentDTO);
    }

    @PatchMapping("/students/{id}")
    public StudentDTO patchStudent(@PathVariable Long id, @RequestBody Map<String, Object> map){
        return studentService.partialUpdateStudent(id,map);
    }
}
