package com.edtech.virtualclassroom;

import java.util.*;
import java.util.logging.Logger;
import java.util.logging.Level;

public class ClassroomManager {
    private static final Logger logger = Logger.getLogger(ClassroomManager.class.getName());
    private final Map<String, Classroom> classrooms = new HashMap<>();

    public void addClassroom(String name) {
        try {
            Classroom classroom = new Classroom(name);
            if (classrooms.containsKey(name)) {
                throw new IllegalArgumentException("Classroom " + name + " already exists");
            }
            classrooms.put(name, classroom);
            logger.info("Classroom " + name + " has been created.");
            System.out.println("Classroom " + name + " has been created.");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Failed to add classroom: " + name, e);
            throw e;
        }
    }

    public void removeClassroom(String name) throws ClassroomNotFoundException {
        if (!classrooms.containsKey(name)) {
            throw new ClassroomNotFoundException("Classroom " + name + " does not exist");
        }
        classrooms.remove(name);
        logger.info("Classroom " + name + " has been removed.");
        System.out.println("Classroom " + name + " has been removed.");
    }

    public void listClassrooms() {
        if (classrooms.isEmpty()) {
            System.out.println("No classrooms available.");
        } else {
            System.out.println("Classrooms:");
            for (String name : classrooms.keySet()) {
                System.out.println("- " + name);
            }
        }
    }

    public void addStudent(String studentId, String className) throws ClassroomNotFoundException {
        Classroom classroom = classrooms.get(className);
        if (classroom == null) {
            throw new ClassroomNotFoundException("Classroom " + className + " does not exist");
        }
        try {
            Student student = new Student(studentId);
            classroom.addStudent(student);
            logger.info("Student " + studentId + " has been enrolled in " + className + ".");
            System.out.println("Student " + studentId + " has been enrolled in " + className + ".");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Failed to add student: " + studentId + " to " + className, e);
            throw e;
        }
    }

    public void listStudents(String className) throws ClassroomNotFoundException {
        Classroom classroom = classrooms.get(className);
        if (classroom == null) {
            throw new ClassroomNotFoundException("Classroom " + className + " does not exist");
        }
        Set<Student> students = classroom.getStudents();
        if (students.isEmpty()) {
            System.out.println("No students in " + className + ".");
        } else {
            System.out.println("Students in " + className + ":");
            for (Student s : students) {
                System.out.println("- " + s.getId());
            }
        }
    }

    public void scheduleAssignment(String className, String details) throws ClassroomNotFoundException {
        Classroom classroom = classrooms.get(className);
        if (classroom == null) {
            throw new ClassroomNotFoundException("Classroom " + className + " does not exist");
        }
        try {
            Assignment assignment = new Assignment(details);
            classroom.scheduleAssignment(assignment);
            logger.info("Assignment for " + className + " has been scheduled.");
            System.out.println("Assignment for " + className + " has been scheduled.");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Failed to schedule assignment for " + className, e);
            throw e;
        }
    }

    public void submitAssignment(String studentId, String className, String details)
            throws ClassroomNotFoundException, StudentNotEnrolledException, AssignmentNotFoundException {
        Classroom classroom = classrooms.get(className);
        if (classroom == null) {
            throw new ClassroomNotFoundException("Classroom " + className + " does not exist");
        }
        Student student = new Student(studentId); // safe
        if (!classroom.getStudents().contains(student)) {
            throw new StudentNotEnrolledException("Student " + studentId + " is not enrolled in " + className);
        }
        Assignment assignment = classroom.getAssignmentByDetails(details);
        if (assignment == null) {
            throw new AssignmentNotFoundException(
                    "Assignment with details '" + details + "' not found in " + className);
        }
        try {
            assignment.submit(student);
            logger.info("Assignment submitted by Student " + studentId + " in " + className + ".");
            System.out.println("Assignment submitted by Student " + studentId + " in " + className + ".");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Failed to submit assignment by " + studentId + " in " + className, e);
            throw e;
        }
    }
}