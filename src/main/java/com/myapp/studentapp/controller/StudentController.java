package com.myapp.studentapp.controller;

import com.myapp.studentapp.entity.Student;
import com.myapp.studentapp.repository.StudentRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "http://localhost:5173")
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping
    public List<Student> getAllStudents(
            @RequestHeader("role") String role,
            @RequestHeader("username") String username
    ) {

        if (role.equals("ADMIN")) {
            return studentRepository.findAll();
        }

        return studentRepository.findByUsername(username);
    }

    @PostMapping
    public Student addStudent(
            @RequestBody Student student,
            @RequestHeader("role") String role
    ) {

        if (!role.equals("ADMIN")) {
            throw new RuntimeException(
                    "Only Admin can add students"
            );
        }

        return studentRepository.save(student);
    }

    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable Long id,
            @RequestBody Student updatedStudent,
            @RequestHeader("role") String role
    ) {

        if (!role.equals("ADMIN")) {
            throw new RuntimeException(
                    "Only Admin can update students"
            );
        }

        Student student =
                studentRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Student not found"));

        student.setName(updatedStudent.getName());
        student.setCourse(updatedStudent.getCourse());
        student.setMarks(updatedStudent.getMarks());
        student.setUsername(updatedStudent.getUsername());

        return studentRepository.save(student);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(
            @PathVariable Long id,
            @RequestHeader("role") String role
    ) {

        if (!role.equals("ADMIN")) {
            throw new RuntimeException(
                    "Only Admin can delete students"
            );
        }

        Student student =
                studentRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Student not found"));

        studentRepository.delete(student);

        return "Student deleted successfully";
    }
}