# Student Course Registration JDBC Project

## 📖 Overview
This project demonstrates a **multi‑table JDBC application** with:
- Students, Courses, and Enrollments tables
- CRUD operations
- Foreign key relationships
- Transaction handling (commit/rollback)
- Exception translation into user‑friendly messages
- Menu‑driven console interface

---

## 🚀 Getting Started

### 1. Clone the Repository
```bash
git clone https://github.com/your-username/student-registration-jdbc.git
cd student-registration-jdbc


2. Set Up the Database
Open MySQL and run the provided SQL script (StudentRegistration.sql).

This will:

Create the database StudentRegistrationDB
Create tables: students, courses, enrollments
Insert sample data

```cmd : mysql -u root -p < StudentRegistration.sql

3. Configure Database Connection
Open DBUtil.java

Update the connection string, username, and password to match your local MySQL setup:
```
private static final String URL = "jdbc:mysql://localhost:3306/StudentRegistrationDB";
private static final String USER = "root";
private static final String PASSWORD = "your_password"; // hence your_password = your mysql database password
```

4. Build the Project
Ensure you have JDK 17+ installed

Compile the project:
``` javac -d bin src/com/library/**/*.java


5. Run the Application
``` java -cp bin com.library.main.MainApp


### Usage
After running, you’ll see a menu:

--- Student Course Registration ---
1. Add Student
2. Update Student
3. Delete Student
4. Add Course
5. Update Course
6. Delete Course
7. Enroll Student in Course
8. Unenroll Student from Course
9. View All Students
10. View All Courses
11. View All Enrollments
12. Exit

--- Choose an option by entering the number.

--- Follow prompts to add/update/delete students and courses, or manage enrollments.

## 👨‍💻 Author
- **Name**: Abhijeet Rejendra Kulkarni
- **Role**: B.Tech. Mechanical Engineering, VIIT(Pune).
- **Currently: Pursuing Advanced Computing at Sunbeam CDAC  
