package org.example.controller;

import org.example.entity.Student;
import org.example.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService)
    {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student)
    {
       Student response =  studentService.createStudent(student);
       return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable("id") Long id)
    {
        Student response = studentService.getStudent(id);
        if(response == null)
        {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(response);

    }

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudent()
    {
        List<Student> response = studentService.getAllStudent();

        return ResponseEntity.ok(response);

    }


}
