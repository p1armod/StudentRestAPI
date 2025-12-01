package org.example.service.serviceImplementation;

import lombok.RequiredArgsConstructor;
import org.example.dto.AddStudentDTO;
import org.example.dto.StudentDTO;
import org.example.entity.Student;
import org.example.repository.StudentRepository;
import org.example.service.StudentService;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDTO> getAllStudents() {
        List<Student>  students = studentRepository.findAll();
        return modelMapper.map(
                students,
                new TypeToken<List<StudentDTO>>() {}.getType()
        );
    }

    @Override
    public StudentDTO saveStudent(AddStudentDTO studentDTO) {
        StudentDTO newStudentDTO = modelMapper.map(studentDTO, StudentDTO.class);
        Student student = modelMapper.map(newStudentDTO, Student.class);
        Student savedStudent = studentRepository.save(student);
        return modelMapper.map(savedStudent, StudentDTO.class);
    }

    @Override
    public StudentDTO deleteStudent(Long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("No Student with that ID");
        }
        return modelMapper.map(studentRepository.findById(id).get(), StudentDTO.class);
    }

    @Override
    public StudentDTO updateStudent(Long id, AddStudentDTO addStudentDTO) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("No Student with that ID"));
        modelMapper.map(addStudentDTO, student);
        return modelMapper.map(studentRepository.save(student), StudentDTO.class);
    }

    @Override
    public StudentDTO partialUpdateStudent(Long id, Map<String,Object> map) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("No Student with that ID"));
        map.forEach((field,value)->{
            switch(field){
                case "name":
                    student.setName((String)value);
                    break;
                case "email":
                    student.setEmail((String)value);
                    break;
                default:
                    throw new IllegalArgumentException("Invalid field");
            }
        });
        return modelMapper.map(studentRepository.save(student), StudentDTO.class);
    }
}
