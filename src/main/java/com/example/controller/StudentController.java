package com.example.controller;

import com.example.model.Student;
import com.example.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "*")
public class StudentController {

    @Autowired
    private StudentService studentService;

    /**
     * Get all students
     * GET /api/students
     */
    @GetMapping
    public ResponseEntity<?> getAllStudents() {
        try {
            List<Student> students = studentService.getAllStudents();
            Map<String, Object> response = new HashMap<>();
            response.put("code", 200);
            response.put("message", "Success");
            response.put("data", students);
            response.put("count", students.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return buildErrorResponse("Failed to retrieve students", e);
        }
    }

    /**
     * Get student by ID
     * GET /api/students/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable int id) {
        try {
            Student student = studentService.getStudentById(id);
            if (student == null) {
                return buildErrorResponseNotFound("Student not found");
            }
            Map<String, Object> response = new HashMap<>();
            response.put("code", 200);
            response.put("message", "Success");
            response.put("data", student);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return buildErrorResponse("Failed to retrieve student", e);
        }
    }

    /**
     * Search students by name
     * GET /api/students/search?name=xxx
     */
    @GetMapping("/search/by-name")
    public ResponseEntity<?> searchByName(@RequestParam(required = false) String name) {
        try {
            List<Student> students = studentService.searchByName(name);
            Map<String, Object> response = new HashMap<>();
            response.put("code", 200);
            response.put("message", "Success");
            response.put("data", students);
            response.put("count", students.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return buildErrorResponse("Failed to search students", e);
        }
    }

    /**
     * Add a new student
     * POST /api/students
     */
    @PostMapping
    public ResponseEntity<?> addStudent(@RequestBody Student student) {
        try {
            if (student.getName() == null || student.getStudentId() == null) {
                return buildErrorResponseBadRequest("Name and StudentId are required");
            }
            boolean success = studentService.addStudent(student);
            if (success) {
                Map<String, Object> response = new HashMap<>();
                response.put("code", 201);
                response.put("message", "Student added successfully");
                response.put("data", student);
                return ResponseEntity.status(HttpStatus.CREATED).body(response);
            } else {
                return buildErrorResponse("Failed to add student", null);
            }
        } catch (Exception e) {
            return buildErrorResponse("Failed to add student", e);
        }
    }

    /**
     * Update student information
     * PUT /api/students/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable int id, @RequestBody Student student) {
        try {
            Student existingStudent = studentService.getStudentById(id);
            if (existingStudent == null) {
                return buildErrorResponseNotFound("Student not found");
            }
            student.setId(id);
            boolean success = studentService.updateStudent(student);
            if (success) {
                Map<String, Object> response = new HashMap<>();
                response.put("code", 200);
                response.put("message", "Student updated successfully");
                response.put("data", student);
                return ResponseEntity.ok(response);
            } else {
                return buildErrorResponse("Failed to update student", null);
            }
        } catch (Exception e) {
            return buildErrorResponse("Failed to update student", e);
        }
    }

    /**
     * Delete student
     * DELETE /api/students/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable int id) {
        try {
            Student existingStudent = studentService.getStudentById(id);
            if (existingStudent == null) {
                return buildErrorResponseNotFound("Student not found");
            }
            boolean success = studentService.deleteStudent(id);
            if (success) {
                Map<String, Object> response = new HashMap<>();
                response.put("code", 200);
                response.put("message", "Student deleted successfully");
                return ResponseEntity.ok(response);
            } else {
                return buildErrorResponse("Failed to delete student", null);
            }
        } catch (Exception e) {
            return buildErrorResponse("Failed to delete student", e);
        }
    }

    /**
     * Get statistics
     * GET /api/students/stats/total
     */
    @GetMapping("/stats/total")
    public ResponseEntity<?> getStatistics() {
        try {
            int totalCount = studentService.getTotalCount();
            Map<String, Object> response = new HashMap<>();
            response.put("code", 200);
            response.put("message", "Success");
            Map<String, Integer> stats = new HashMap<>();
            stats.put("totalStudents", totalCount);
            response.put("data", stats);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return buildErrorResponse("Failed to get statistics", e);
        }
    }

    // Helper methods
    private ResponseEntity<?> buildErrorResponse(String message, Exception e) {
        Map<String, Object> response = new HashMap<>();
        response.put("code", 500);
        response.put("message", message);
        if (e != null) {
            response.put("error", e.getMessage());
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

    private ResponseEntity<?> buildErrorResponseNotFound(String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("code", 404);
        response.put("message", message);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    private ResponseEntity<?> buildErrorResponseBadRequest(String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("code", 400);
        response.put("message", message);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}