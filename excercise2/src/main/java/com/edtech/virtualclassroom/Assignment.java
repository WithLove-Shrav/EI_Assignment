package com.edtech.virtualclassroom;

import java.util.HashSet;
import java.util.Set;

public class Assignment {
    private final String details;
    private final Set<Student> submittedStudents = new HashSet<>();

    public Assignment(String details) {
        if (details == null || details.trim().isEmpty()) {
            throw new IllegalArgumentException("Assignment details cannot be null or empty");
        }
        this.details = details;
    }

    public String getDetails() {
        return details;
    }

    public void submit(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        submittedStudents.add(student);
    }

    public boolean isSubmittedBy(Student student) {
        return submittedStudents.contains(student);
    }

    public Set<Student> getSubmittedStudents() {
        return new HashSet<>(submittedStudents);
    }

    @Override
    public String toString() {
        return "Assignment{details='" + details + "', submissions=" + submittedStudents.size() + "}";
    }
}