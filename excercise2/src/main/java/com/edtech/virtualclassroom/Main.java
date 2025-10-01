package com.edtech.virtualclassroom;

import java.util.Scanner;
import java.util.logging.Logger;
import java.util.logging.Level;
import java.util.logging.ConsoleHandler;
import java.util.logging.SimpleFormatter;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    static {
        // Configure logging
        Logger rootLogger = Logger.getLogger("");
        rootLogger.setLevel(Level.INFO);
        ConsoleHandler handler = new ConsoleHandler();
        handler.setLevel(Level.INFO);
        handler.setFormatter(new SimpleFormatter());
        rootLogger.addHandler(handler);
    }

    public static void main(String[] args) {
        ClassroomManager manager = new ClassroomManager();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Virtual Classroom Manager");
        System.out.println("Available Commands:");
        System.out.println("add_classroom <name>");
        System.out.println("remove_classroom <name>");
        System.out.println("list_classrooms");
        System.out.println("add_student <id> <class_name>");
        System.out.println("list_students <class_name>");
        System.out.println("schedule_assignment <class_name> <details>");
        System.out.println("submit_assignment <id> <class_name> <details>");
        System.out.println("exit");
        System.out.println("Enter commands:");

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty())
                continue;
            String[] parts = line.split("\\s+", 2); // split on whitespace, command and rest
            String command = parts[0].toLowerCase();
            String arguments = parts.length > 1 ? parts[1] : "";

            try {
                switch (command) {
                    case "add_classroom":
                        if (arguments.isEmpty()) {
                            System.out.println("Usage: add_classroom <name>");
                            break;
                        }
                        manager.addClassroom(arguments);
                        break;
                    case "remove_classroom":
                        if (arguments.isEmpty()) {
                            System.out.println("Usage: remove_classroom <name>");
                            break;
                        }
                        manager.removeClassroom(arguments);
                        break;
                    case "list_classrooms":
                        manager.listClassrooms();
                        break;
                    case "add_student":
                        String[] addStudArgs = arguments.split("\\s+", 2);
                        if (addStudArgs.length < 2) {
                            System.out.println("Usage: add_student <id> <class_name>");
                            break;
                        }
                        manager.addStudent(addStudArgs[0], addStudArgs[1]);
                        break;
                    case "list_students":
                        if (arguments.isEmpty()) {
                            System.out.println("Usage: list_students <class_name>");
                            break;
                        }
                        manager.listStudents(arguments);
                        break;
                    case "schedule_assignment":
                        String[] schedArgs = arguments.split("\\s+", 2);
                        if (schedArgs.length < 2) {
                            System.out.println("Usage: schedule_assignment <class_name> <details>");
                            break;
                        }
                        manager.scheduleAssignment(schedArgs[0], schedArgs[1]);
                        break;
                    case "submit_assignment":
                        // For details with spaces, take id, class_name, and rest as details
                        String[] tokens = arguments.split("\\s+", 3);
                        if (tokens.length < 3) {
                            System.out.println("Usage: submit_assignment <id> <class_name> <details>");
                            break;
                        }
                        manager.submitAssignment(tokens[0], tokens[1], tokens[2]);
                        break;
                    case "exit":
                        System.out.println("Exiting Virtual Classroom Manager. Goodbye!");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Unknown command: " + command + ". Type 'exit' to quit.");
                        break;
                }
            } catch (ClassroomNotFoundException | StudentNotEnrolledException | AssignmentNotFoundException
                    | IllegalArgumentException e) {
                logger.log(Level.WARNING, "Error processing command: " + line, e);
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Unexpected error processing command: " + line, e);
                System.out.println("An unexpected error occurred. Please try again.");
            }
        }
    }
}
