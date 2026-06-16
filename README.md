# 学生信息管理系统

## 📋 项目简介

基于 **Spring Boot** 和 **MyBatis** 开发的学生信息管理系统，提供完整的学生信息 CRUD 操作和查询功能。该系统采用前后分离架构，提供 RESTful API 接口，数据持久化到 MySQL 数据库。

## ✨ 功能特性

- ✅ **添加学生** - 新增学生信息，自动保存到数据库
- ✅ **查询学生** - 查询所有学生或按 ID 查询单个学生
- ✅ **搜索学生** - 按姓名模糊搜索学生
- ✅ **修改学生** - 更新学生的年龄、成绩等信息
- ✅ **删除学生** - 删除指定学生记录
- ✅ **统计学生** - 获取学生总数

## 🛠 技术栈

| 技术 | 版本 | 用途 |
|------|------|------|
| Spring Boot | 2.7.14 | Web 框架 |
| MyBatis | 2.2.2 | 持久化框架 |
| MySQL | 5.7+ | 数据库 |
| Lombok | 1.18+ | 代码生成 |
| Java | 1.8+ | 编程语言 |

## 📁 项目结构

```
src/main/java/com/example/
├── StudentManagementApplication.java    # 启动类
├── controller/
│   └── StudentController.java           # RESTful API 控制器
├── service/
│   ├── StudentService.java              # 业务逻辑接口
│   └── impl/
│       └── StudentServiceImpl.java       # 业务逻辑实现
├── mapper/
│   └── StudentMapper.java               # MyBatis 数据库操作接口
└── model/
    └── Student.java                     # 学生实体类

src/main/resources/
├── application.yml                      # Spring Boot 配置文件
└── mapper/
    └── StudentMapper.xml                # MyBatis SQL 映射文件
```

## 🚀 快速开始

### 前置要求
- JDK 1.8+
- Maven 3.6+
- MySQL 5.7+

### 1️⃣ 数据库初始化

```sql
-- 创建数据库
CREATE DATABASE student_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 使用数据库
USE student_db;

-- 创建学生表
CREATE TABLE student (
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
```

### 2️⃣ 配置数据库连接

编辑 `src/main/resources/application.yml`，修改数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/student_db?useUnicode=true&characterEncoding=utf8&serverTimezone=UTC
    username: root          # 修改为你的 MySQL 用户名
    password: 123456        # 修改为你的 MySQL 密码
    driver-class-name: com.mysql.cj.jdbc.Driver
```

### 3️⃣ 项目编译和运行

```bash
# 进入项目目录
cd student-management-system

# 编译项目
mvn clean package

# 运行项目
mvn spring-boot:run

# 或者直接运行 JAR 包
java -jar target/student-management-system-1.0.0.jar
```

看到以下输出表示启动成功：
```
✅ Student Management System started successfully!
📝 API Documentation: http://localhost:8080/api/swagger-ui.html
```

## 📡 API 接口文档

### 基础 URL
```
http://localhost:8080/api
```

### 接口列表

#### 1. 获取所有学生
```http
GET /api/students
```

**响应示例：**
```json
{
  "code": 200,
  "message": "Success",
  "data": [
    {
      "id": 1,
      "name": "张三",
      "studentId": "2023001",
      "age": 20,
      "score": 88.5,
      "createdAt": "2024-01-15T10:30:00",
      "updatedAt": "2024-01-15T10:30:00"
    }
  ],
  "count": 1
}
```

#### 2. 按 ID 查询学生
```http
GET /api/students/{id}
```

**参数：**
- `id` (整数，路径参数) - 学生 ID

**响应示例：**
```json
{
  "code": 200,
  "message": "Success",
  "data": {
    "id": 1,
    "name": "张三",
    "studentId": "2023001",
    "age": 20,
    "score": 88.5,
    "createdAt": "2024-01-15T10:30:00",
    "updatedAt": "2024-01-15T10:30:00"
  }
}
```

#### 3. 按姓名搜索学生
```http
GET /api/students/search/by-name?name=张
```

**参数：**
- `name` (字符串，查询参数) - 学生姓名（支持模糊搜索）

#### 4. 添加学生
```http
POST /api/students
Content-Type: application/json

{
  "name": "李四",
  "studentId": "2023002",
  "age": 21,
  "score": 90.5
}
```

**响应示例：**
```json
{
  "code": 201,
  "message": "Student added successfully",
  "data": {
    "id": 2,
    "name": "李四",
    "studentId": "2023002",
    "age": 21,
    "score": 90.5,
    "createdAt": "2024-01-15T11:00:00",
    "updatedAt": "2024-01-15T11:00:00"
  }
}
```

#### 5. 更新学生信息
```http
PUT /api/students/{id}
Content-Type: application/json

{
  "name": "李四",
  "age": 22,
  "score": 92.0
}
```

#### 6. 删除学生
```http
DELETE /api/students/{id}
```

#### 7. 获取学生统计信息
```http
GET /api/students/stats/total
```

**响应示例：**
```json
{
  "code": 200,
  "message": "Success",
  "data": {
    "totalStudents": 10
  }
}
```

## 🧪 测试 API

使用 cURL 测试：

```bash
# 获取所有学生
curl -X GET http://localhost:8080/api/students

# 添加学生
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{"name":"张三","studentId":"2023001","age":20,"score":88.5}'

# 按 ID 查询
curl -X GET http://localhost:8080/api/students/1

# 更新学生
curl -X PUT http://localhost:8080/api/students/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"张三","age":21,"score":90.0}'

# 删除学生
curl -X DELETE http://localhost:8080/api/students/1
```

或使用 Postman 等 API 测试工具进行测试。

## 📚 核心类说明

### Student（实体类）
学生信息的数据模型，包含 id、name、studentId、age、score 等字段。

### StudentController（控制器）
处理所有 HTTP 请求，提供 RESTful API 接口。

### StudentService（业务逻辑层）
处理学生信息的业务逻辑，包括数据验证、业务规则等。

### StudentMapper（数据访问层）
MyBatis 接口，定义数据库操作方法，使用 XML 映射文件实现 SQL 语句。

## 🔧 常见问题

### Q1: 启动报错 "Cannot get a connection, pool error"
**A:** 检查数据库是否启动，MySQL 用户名密码是否正确，数据库和表是否已创建。

### Q2: 如何修改端口号？
**A:** 在 `application.yml` 中修改：
```yaml
server:
  port: 8081  # 改为你需要的端口号
```

### Q3: 如何启用详细的 SQL 日志？
**A:** 在 `application.yml` 中修改：
```yaml
mybatis:
  configuration:
    log-impl: org.apache.ibatis.logging.stdout.StdOutImpl
```

## 📈 项目亮点

1. **标准架构** - 采用 Controller → Service → Mapper 三层架构
2. **RESTful API** - 遵循 REST 规范设计 API
3. **数据验证** - 完善的业务逻辑验证
4. **错误处理** - 统一的错误响应格式
5. **代码简洁** - 使用 Lombok 简化 getter/setter
6. **SQL 优化** - 使用 MyBatis 动态 SQL 提高查询效率

## 🚦 开发规范

- 使用 Maven 管理依赖
- 遵循 Java 命名规范
- 业务逻辑与控制器分离
- 数据库操作统一通过 Mapper 接口
- 异常统一处理

## 📝 简历说法

```
• 使用 Spring Boot + MyBatis 框架开发学生管理系统
• 实现学生信息的增删改查等核心功能
• 设计 RESTful API 接口，支持多种查询方式
• 采用三层架构（Controller-Service-Mapper），代码结构清晰
• 掌握 Spring IoC/DI 核心机制、MyBatis 动态 SQL、数据库设计等技术
```

## 📦 项目打包部署

```bash
# 打包项目
mvn clean package -DskipTests

# 生成的 JAR 包位于 target 目录
# 运行 JAR 包
java -jar target/student-management-system-1.0.0.jar
```

## 🤝 贡献指南

欢迎提交 Issue 和 Pull Request！

## 📄 许可证

MIT License

## 👨‍💻 作者

[你的名字]

---

**最后更新：** 2024-01-15  
**项目版本：** 1.0.0