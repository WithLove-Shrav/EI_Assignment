Virtual Classroom Manager
A terminal-based application for managing virtual classrooms, built in Java. This application allows users to add classrooms, enroll students, schedule assignments, and handle submissions through a command-line interface.
Features

Classroom Management: Add, remove, and list virtual classrooms.
Student Management: Enroll students into classrooms and list enrolled students.
Assignment Management: Schedule assignments for classrooms and allow students to submit them.
Command-Line Interface: Simple text-based commands for all operations.
Logging and Error Handling: Comprehensive logging and exception handling for robustness.
Defensive Programming: Input validations and safe operations.

Design Principles

SOLID Principles: Code adheres to Single Responsibility, Open-Closed, Liskov Substitution, Interface Segregation, and Dependency Inversion principles.
Design Patterns: Utilizes Factory pattern for object creation, Command pattern implicitly through method dispatching.
OOP: Pure object-oriented design with encapsulation, inheritance, and polymorphism.
Performance: Efficient data structures (HashMap, HashSet) for O(1) lookups.

Project Structure

src/
└── main/
    └── java/
        └── com/
            └── edtech/
                └── virtualclassroom/
                    ├── Main.java
                    ├── ClassroomManager.java
                    ├── Classroom.java
                    ├── Student.java
                    ├── Assignment.java
                    ├── ClassroomNotFoundException.java
                    ├── StudentNotEnrolledException.java
                    └── AssignmentNotFoundException.java


Getting Started
Prerequisites

Java 8 or higher
Command-line interface

Compilation:

Compile the Java files:
javac -d bin src/main/java/com/edtech/virtualclassroom/*.java
Or use the provided script:
compile.bat
Running:

Run the application:
java -cp bin com.edtech.virtualclassroom.Main
Or use the provided script:
run.bat

Usage
The application accepts the following commands:

add_classroom <name>: Creates a new classroom.
remove_classroom <name>: Removes an existing classroom.
list_classrooms: Lists all classrooms.
add_student <id> <class_name>: Enrolls a student in a classroom.
list_students <class_name>: Lists students in a classroom.
schedule_assignment <class_name> : Schedules an assignment for a classroom.
submit_assignment <id> <class_name> : Submits an assignment for a student.
exit: Exits the application.

Example session:
add_classroom Math101
Classroom Math101 has been created.
add_student S001 Math101
Student S001 has been enrolled in Math101.
schedule_assignment Math101 Homework1
Assignment for Math101 has been scheduled.
submit_assignment S001 Math101 Homework1
Assignment submitted by Student S001 in Math101.
exit
Exiting Virtual Classroom Manager. Goodbye!
Logging
The application uses Java's built-in logging framework. Logs are output to the console at INFO level and above. Errors are logged with stack traces.
Exception Handling

Custom exceptions for specific error cases (e.g., ClassroomNotFoundException).
Input validation to prevent invalid states.
Graceful error messages for user feedback.

Enhancements and Assumptions

Student IDs and classroom names are unique.
Assignments are identified by their details string within a classroom.
Supports multiple enrollments (a student can be in multiple classrooms).
Details for assignments and classrooms can contain spaces.
No persistence; data is in-memory only.

Author
Shravya Das
License
This project is open-source.

