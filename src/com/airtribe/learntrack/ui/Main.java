package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.List;
import java.util.Scanner;

public class Main {



    private static StudentService studentService = new StudentService();
    private static CourseService courseService = new CourseService();
    private static EnrollmentService enrollmentService = new EnrollmentService();

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        boolean running = true;

        System.out.println("================================");
        System.out.println("   LearnTrack Application Started");
        System.out.println("================================");

        while (running) {
            showMainMenu();

            try {
                int choice = sc.nextInt();
                sc.nextLine(); // clear buffer

                switch (choice) {
                    case 1 -> addStudent(sc);
                    case 2 -> viewStudents();
                    case 3 -> addCourse(sc);
                    case 4 -> viewCourses();
                    case 5 -> enrollStudent(sc);
                    case 6 -> viewEnrollmentsByStudent(sc);
                    case 0 -> {
                        running = false;
                        System.out.println("Exiting LearnTrack... Bye 👋");
                    }
                    default -> System.out.println("❌ Invalid option. Try again.");
                }

            } catch (EntityNotFoundException e) {
                System.out.println("⚠ " + e.getMessage());
            } catch (Exception e) {
                System.out.println("⚠ Invalid input. Please try again.");
                sc.nextLine(); // clear buffer
            }
        }
        sc.close();
    }

    // ================= MENU =================

    private static void showMainMenu() {
        System.out.println("\n-------- MAIN MENU --------");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Add Course");
        System.out.println("4. View Courses");
        System.out.println("5. Enroll Student in Course");
        System.out.println("6. View Enrollments by Student");
        System.out.println("0. Exit");
        System.out.print("Choose option: ");
    }

    // ================= STUDENT =================

    private static void addStudent(Scanner sc) {
        System.out.print("First Name: ");
        String firstName = sc.nextLine();

        System.out.print("Last Name: ");
        String lastName = sc.nextLine();

        System.out.print("Batch: ");
        String batch = sc.nextLine();

        Student student = new Student(
                IdGenerator.getNextStudentId(),
                firstName,
                lastName,
                batch
        );

        studentService.addStudent(student);
        System.out.println("✅ Student added successfully!");
    }

    private static void viewStudents() {
        List<Student> students = studentService.getStudents();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("\n--- Students List ---");
        for (Student s : students) {
            System.out.println(
                    s.getId() + " | " +
                            s.getDisplayName() + " | Batch: " +
                            s.getBatch() + " | Active: " +
                            s.isActive()
            );
        }
    }

    // ================= COURSE =================

    private static void addCourse(Scanner sc) {
        System.out.print("Course Name: ");
        String name = sc.nextLine();

        System.out.print("Description: ");
        String desc = sc.nextLine();

        System.out.print("Duration (weeks): ");
        int weeks = sc.nextInt();
        sc.nextLine();

        Course course = new Course(
                IdGenerator.getNextCourseId(),
                name,
                desc,
                weeks
        );

        courseService.addCourse(course);
        System.out.println("✅ Course added successfully!");
    }

    private static void viewCourses() {
        List<Course> courses = courseService.getCourses();

        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }

        System.out.println("\n--- Courses List ---");
        for (Course c : courses) {
            System.out.println(
                    c.getId() + " | " +
                            c.getCourseName() + " | Duration: " +
                            c.getDurationInWeeks() + " weeks | Active: " +
                            c.isActive()
            );
        }
    }

    // ================= ENROLLMENT =================

    private static void enrollStudent(Scanner sc) {
        System.out.print("Student ID: ");
        int studentId = sc.nextInt();

        System.out.print("Course ID: ");
        int courseId = sc.nextInt();
        sc.nextLine();

        Enrollment enrollment = new Enrollment(
                IdGenerator.getNextEnrollmentId(),
                studentId,
                courseId,
                "2025-01-01"
        );

        enrollmentService.enrollStudent(enrollment);
        System.out.println("✅ Student enrolled successfully!");
    }

    private static void viewEnrollmentsByStudent(Scanner sc) {
        System.out.print("Student ID: ");
        int studentId = sc.nextInt();
        sc.nextLine();

        List<Enrollment> enrollments =
                enrollmentService.getEnrollmentsByStudentId(studentId);

        System.out.println("\n--- Enrollments ---");
        for (Enrollment e : enrollments) {
            System.out.println(
                    "EnrollmentId: " + e.getId()
                            + " | CourseId: " + e.getCourseId()
                            + " | Status: " + e.getStatus()
            );
            System.out.println();
        }
    }
}
