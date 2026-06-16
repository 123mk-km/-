-- =====================================================
-- 学生管理系统数据库初始化脚本
-- =====================================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS student_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 使用数据库
USE student_db;

-- 创建学生表
CREATE TABLE IF NOT EXISTS student (
  id INT AUTO_INCREMENT PRIMARY KEY COMMENT '学生ID',
  name VARCHAR(50) NOT NULL COMMENT '学生姓名',
  student_id VARCHAR(20) UNIQUE NOT NULL COMMENT '学号',
  age INT COMMENT '年龄',
  score DOUBLE COMMENT '成绩',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  INDEX idx_name (name),
  INDEX idx_student_id (student_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='学生信息表';

-- 插入测试数据
INSERT INTO student (name, student_id, age, score) VALUES 
('张三', '2023001', 20, 88.5),
('李四', '2023002', 21, 90.0),
('王五', '2023003', 19, 85.5),
('赵六', '2023004', 22, 92.0),
('孙七', '2023005', 20, 87.0);

-- 显示表结构
DESC student;

-- 显示所有记录
SELECT * FROM student;