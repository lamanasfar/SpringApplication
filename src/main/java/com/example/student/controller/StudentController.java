package com.example.student.controller;

import com.example.student.entity.StudentEntity;
import com.example.student.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {
    public final StudentService studentService;


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void addStudent(@RequestBody StudentEntity studentEntity) {
        studentService.addStudents(studentEntity);
    }
    @GetMapping
    public List<StudentEntity> getStudents() {
        return studentService.getStudents();
    }
    @GetMapping("/{id}")
    public StudentEntity getStudentById(@PathVariable Integer id) {
        return studentService.getStudentById(id);
    }

    @PutMapping
    public void updateStudentById(@PathVariable Integer id, StudentEntity newStudentEntity) {
        studentService.updateStudentById(id, newStudentEntity);

    }
    @DeleteMapping
    public void deleteStudentById(@PathVariable Integer id) {
        studentService.deleteStudentById(id);
    }



}
