package com.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    private Integer id;
    private String name;
    private String studentId;
    private Integer age;
    private Double score;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}