package com.example.service.impl;

import com.example.mapper.StudentMapper;
import com.example.model.Student;
import com.example.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentMapper studentMapper;

    @Override
    public List<Student> getAllStudents() {
        return studentMapper.getAllStudents();
    }

    @Override
    public Student getStudentById(int id) {
        return studentMapper.getStudentById(id);
    }

    @Override
    public List<Student> searchByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return getAllStudents();
        }
        return studentMapper.getStudentsByName(name);
    }

    @Override
    public boolean addStudent(Student student) {
        if (student == null || student.getName() == null || student.getStudentId() == null) {
            return false;
        }
        int rows = studentMapper.addStudent(student);
        return rows > 0;
    }

    @Override
    public boolean updateStudent(Student student) {
        if (student == null || student.getId() == null) {
            return false;
        }
        int rows = studentMapper.updateStudent(student);
        return rows > 0;
    }

    @Override
    public boolean deleteStudent(int id) {
        int rows = studentMapper.deleteStudent(id);
        return rows > 0;
    }

    @Override
    public int getTotalCount() {
        return studentMapper.countAll();
    }
}