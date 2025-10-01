package com.edtech.virtualclassroom;

import java.util.*;

public class Classroom {
    private final String name;
    private final Set<Student> students = new HashSet<>();
    private final List<Assignment> assignments = new ArrayList<>();

    public Classroom(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Classroom name cannot be null or empty");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        students.add(student);
    }

    public void removeStudent(Student student) {
        students.remove(student);
    }

    public Set<Student> getStudents() {
        return new HashSet<>(students); // defensive copy
    }

    public void scheduleAssignment(Assignment assignment) {
        if (assignment == null) {
            throw new IllegalArgumentException("Assignment cannot be null");
        }
        assignments.add(assignment);
    }

    public List<Assignment> getAssignments() {
        return new ArrayList<>(assignments); // defensive copy
    }

    public Assignment getAssignmentByDetails(String details) {
        for (Assignment a : assignments) {
            if (a.getDetails().equals(details)) {
                return a;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "Classroom{name='" + name + "', students=" + students.size() + ", assignments=" + assignments.size()
                + "}";
    }
}
