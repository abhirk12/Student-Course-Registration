# Student Course Registration Project – Concepts Used

## 1. Database Concepts
- **Multiple Tables**: `students`, `courses`, `enrollments`
- **Normalization**: Removed redundant course field from `students`, used `enrollments` for many‑to‑many relationship
- **Primary Keys & Auto Increment**: Unique identifiers for each table
- **Foreign Keys**: Enforced relationships between students and courses
- **Joins**: Used in `EnrollmentDAO.getEnrollments()` to fetch combined data
- **Constraints**: `NOT NULL`, `UNIQUE`, `CHECK`, `ON DELETE CASCADE`

## 2. JDBC Concepts
- **Connection Handling**: `DBUtil.getConnection()` for database connectivity
- **PreparedStatement**: Safe parameterized queries to prevent SQL injection
- **ResultSet**: Iterating over query results
- **Transaction Management**: `setAutoCommit(false)`, `commit()`, `rollback()` in enrollment operations
- **Exception Translation**: Catching `SQLException` and converting to custom exceptions

## 3. Java OOP Concepts
- **Encapsulation**: `Student`, `Course`, `Enrollment` POJOs with private fields and getters/setters
- **Inheritance**: Custom exception hierarchy (`GlobalException` → `StudentNotFoundException`, etc.)
- **Polymorphism**: Overriding `toString()` for meaningful object display
- **Abstraction**: DAO layer hides database logic, Service layer exposes clean methods
- **Composition**: Service layer uses DAO objects internally

## 4. Exception Handling
- **Global Exception Hierarchy**: `GlobalException` as base
- **Domain‑Specific Exceptions**: `StudentNotFoundException`, `CourseNotFoundException`, `EnrollmentNotFoundException`, `DatabaseException`
- **User‑Friendly Messages**: Translating SQL errors into clear messages for end‑users

## 5. Project Architecture
- **Layered Design**:
  - **DAO Layer** → Direct database operations
  - **Service Layer** → Business logic, exception propagation
  - **MainApp** → Menu‑driven console interface
- **Separation of Concerns**: Each layer has a distinct responsibility
- **Reusable Components**: `InputUtil` for standardized input handling

## 6. Practical Features
- **Menu‑Driven Program**: Console interface for CRUD and enrollment operations
- **CRUD Operations**: Add, update, delete, list students/courses
- **Many‑to‑Many Relationship**: Students ↔ Courses via enrollments
- **Transaction Rollback**: Ensures data consistency on enrollment failure
- **Dry‑Run Friendly**: Clear outputs for exam/demo purposes
