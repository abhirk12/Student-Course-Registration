package com.library.main;

import com.library.pojo.Course;
import com.library.pojo.Student;
import com.library.service.RegistrationService;
import com.library.util.InputUtil;

public class MainApp {
    private static RegistrationService service = new RegistrationService();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Student Course Registration ---");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Add Course");
            System.out.println("5. Update Course");
            System.out.println("6. Delete Course");
            System.out.println("7. Enroll Student in Course");
            System.out.println("8. Unenroll Student from Course");
            System.out.println("9. View All Students");
            System.out.println("10. View All Courses");
            System.out.println("11. View All Enrollments");
            System.out.println("12. Exit");

            int choice = InputUtil.getIntInput("Enter choice (1-12): ", 1, 12);

            try {
                switch (choice) {
                    case 1 -> {
                        String name = InputUtil.getStringInput("Enter student name: ");
                        String address = InputUtil.getStringInput("Enter address: ");
                        service.registerStudent(new Student(0, name, address));
                        System.out.println("Student added.");
                    }
                    case 2 -> {
                        int sidUpdate = InputUtil.getIntInput("Enter studentId to update: ", 1, Integer.MAX_VALUE);
                        String newName = InputUtil.getStringInput("Enter new name: ");
                        String newAddress = InputUtil.getStringInput("Enter new address: ");
                        service.updateStudent(new Student(sidUpdate, newName, newAddress));
                        System.out.println("Student updated.");
                    }
                    case 3 -> {
                        int sidDelete = InputUtil.getIntInput("Enter studentId to delete: ", 1, Integer.MAX_VALUE);
                        service.deleteStudent(sidDelete);
                        System.out.println("Student deleted.");
                    }
                    case 4 -> {
                        String cname = InputUtil.getStringInput("Enter course name: ");
                        int duration = InputUtil.getIntInput("Enter duration (months): ", 1, 60);
                        service.addCourse(new Course(0, cname, duration));
                        System.out.println("Course added.");
                    }
                    case 5 -> {
                        int cidUpdate = InputUtil.getIntInput("Enter courseId to update: ", 1, Integer.MAX_VALUE);
                        String newCname = InputUtil.getStringInput("Enter new course name: ");
                        int newDuration = InputUtil.getIntInput("Enter new duration: ", 1, 60);
                        service.updateCourse(new Course(cidUpdate, newCname, newDuration));
                        System.out.println("Course updated.");
                    }
                    case 6 -> {
                        int cidDelete = InputUtil.getIntInput("Enter courseId to delete: ", 1, Integer.MAX_VALUE);
                        service.deleteCourse(cidDelete);
                        System.out.println("Course deleted.");
                    }
                    case 7 -> {
                        int sidEnroll = InputUtil.getIntInput("Enter studentId: ", 1, Integer.MAX_VALUE);
                        int cidEnroll = InputUtil.getIntInput("Enter courseId: ", 1, Integer.MAX_VALUE);
                        service.enroll(sidEnroll, cidEnroll);
                    }
                    case 8 -> {
                        int eidDelete = InputUtil.getIntInput("Enter enrollmentId to delete: ", 1, Integer.MAX_VALUE);
                        service.unenroll(eidDelete);
                        System.out.println("Enrollment removed.");
                    }
                    case 9 -> service.listStudents().forEach(System.out::println);
                    case 10 -> service.listCourses().forEach(System.out::println);
                    case 11 -> service.listEnrollments().forEach(System.out::println);
                    case 12 -> {
                        System.out.println("Exiting program...");
                        System.exit(0);
                    }
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
