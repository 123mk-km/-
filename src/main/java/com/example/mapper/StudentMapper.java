package com.example.mapper;

import com.example.model.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface StudentMapper {
    /**
     * Query all students
     */
    List<Student> getAllStudents();

    /**
     * Query student by ID
     */
    Student getStudentById(@Param("id") int id);

    /**
     * Query students by name
     */
    List<Student> getStudentsByName(@Param("name") String name);

    /**
     * Add a new student
     */
    int addStudent(Student student);

    /**
     * Update student information
     */
    int updateStudent(Student student);

    /**
     * Delete student by ID
     */
    int deleteStudent(@Param("id") int id);

    /**
     * Count total students
     */
    int countAll();
}