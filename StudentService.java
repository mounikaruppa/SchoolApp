package com.example.school.service;

import java.util.List;
import com.example.school.entity.Student;

public interface StudentService {
    List<Student> getAllStudents();
    void saveStudent(Student student);
    Student getStudentById(Long id);
    void deleteStudentById(Long id);
}
