# LearnTrack – Student & Course Management System (Core Java)

LearnTrack is a **console-based Student & Course Management System** built using **Core Java**.  
The project is designed to strengthen Java fundamentals such as **OOP, collections, exception handling, and clean code practices**.

This application allows administrators to manage:
- Students
- Courses
- Enrollments

All data is stored **in-memory** using `ArrayList`.

---

## 🚀 Features

### Student Management
- Add new students
- View all students
- Search student by ID
- Soft delete using active flag

### Course Management
- Add new courses
- View all courses
- Activate / deactivate courses

### Enrollment Management
- Enroll a student in a course
- View enrollments by student
- Track enrollment status

---

## 🧠 Concepts Covered

- Core Java (JDK 17)
- Object-Oriented Programming
  - Encapsulation
  - Inheritance
  - Polymorphism
- Constructors & Method Overriding
- `static` variables and methods
- Collections (`ArrayList`)
- Custom Exception Handling
- Menu-driven Console Application
- Layered Architecture

---

## 🗂️ Project Structure
com.airtribe.learntrack
├── constants
│   ├── AppConstants
│   └── MenuOptions
│
├── entity
│   ├── Person
│   ├── Student
│   ├── Course
│   └── Enrollment
│
├── enums
│   ├── CourseStatus
│   └── EnrollmentStatus
│
├── exception
│   ├── EntityNotFoundException
│   └── InvalidInputException
│
├── repository
│   ├── StudentRepository
│   ├── CourseRepository
│   └── EnrollmentRepository
│
├── service
│   ├── StudentService
│   ├── CourseService
│   └── EnrollmentService
│
├── util
│   ├── IdGenerator
│   └── InputValidator
│
└── ui
    └── Main

## 📐 Class Diagram

The class diagram represents the static structure of the system including:
- Inheritance (`Student extends Person`)
- Associations between Enrollment, Student, and Course
- Service-to-Entity relationships

> 📌 The class diagram image is available in the repository as `class-diagram.jpg`.

---

## ▶️ How to Run the Project

### Prerequisites
- Java JDK 17 or above
- IntelliJ IDEA / VS Code / any Java IDE

### Steps
1. Clone the repository
   ```bash
   git clone <https://github.com/UmangMehar/LearnTrack.git>

    Open the project in your IDE

    Navigate to:

com.airtribe.learntrack.ui.Main

Run the Main class

Use the console menu to interact with the application
