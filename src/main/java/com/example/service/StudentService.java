package com.example.service;

import com.example.model.Student;
import java.util.List;

public interface StudentService {
    /**
     * Get all students
     */
    List<Student> getAllStudents();

    /**
     * Get student by ID
     */
    Student getStudentById(int id);

    /**
     * Search students by name
     */
    List<Student> searchByName(String name);

    /**
     * Add a new student
     */
    boolean addStudent(Student student);

    /**
     * Update student
     */
    boolean updateStudent(Student student);

    /**
     * Delete student
     */
    boolean deleteStudent(int id);

    /**
     * Get total count of students
     */
    int getTotalCount();
}