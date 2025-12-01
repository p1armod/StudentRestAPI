package org.example.service;

import org.example.dto.AddStudentDTO;
import org.example.dto.StudentDTO;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public interface StudentService {

    List<StudentDTO> getAllStudents();

    StudentDTO saveStudent(AddStudentDTO studentDTO);

    StudentDTO deleteStudent(Long id);

    StudentDTO updateStudent(Long id, AddStudentDTO studentDTO);

    StudentDTO partialUpdateStudent(Long id, Map<String,Object> map);
}
