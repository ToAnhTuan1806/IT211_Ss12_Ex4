package com.example.ex4.service.impl;

import com.example.ex4.exception.StudentNotFoundException;
import com.example.ex4.model.Student;
import com.example.ex4.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final List<Student> students = new ArrayList<>();
    private Long nextId = 1L;

    public StudentServiceImpl() {
        students.add(new Student(nextId++, "SV001", "Nguyen Van A", "Java Backend", 3.2));
        students.add(new Student(nextId++, "SV002", "Tran Thi B", "Web Fullstack", 3.6));
    }

    @Override
    public List<Student> getAllStudents() {
        return students;
    }

    @Override
    public Student getStudentById(Long id) {
        return students.stream()
                .filter(student -> student.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    @Override
    public Student createStudent(Student student) {
        student.setId(nextId++);
        students.add(student);
        return student;
    }

    @Override
    public Student updateStudent(Long id, Student student) {
        Student existingStudent = getStudentById(id);

        existingStudent.setStudentCode(student.getStudentCode());
        existingStudent.setFullName(student.getFullName());
        existingStudent.setMajor(student.getMajor());
        existingStudent.setGpa(student.getGpa());

        return existingStudent;
    }

    @Override
    public void deleteStudent(Long id) {
        Student existingStudent = getStudentById(id);
        students.remove(existingStudent);
    }
}