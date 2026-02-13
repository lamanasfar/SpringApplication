package com.example.student.service;

import com.example.student.entity.StudentEntity;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Getter
@Service
public class StudentService {
    public List<StudentEntity> students = new ArrayList<>();

    public StudentEntity getStudentById(Integer id) {
        return students.get(id);
    }
    public void addStudents(StudentEntity studentEntity) {
        students.add(studentEntity);
    }
    public void deleteStudentById(Integer id) {
        students.remove(id.byteValue());
    }
    public void updateStudentById(Integer id,StudentEntity newstudentEntity) {
        var entity = students.get(id);
        entity.setName(newstudentEntity.getName());
        entity.setAge(newstudentEntity.getAge());
        entity.setEmail(newstudentEntity.getEmail());
        students.set(id, newstudentEntity);

    }
}
