package baitap;

import java.util.ArrayList;
import java.util.Scanner;

public class processing {
    Scanner scanner = new Scanner(System.in);

    // Insert one or multiple students
    public void insertListStudent(ArrayList<student> studentList) {
        while (true) {
            System.out.println("\n=== ADD STUDENT ===");
            student student = new student();
            student.insertStudent(studentList);
            studentList.add(student);

            System.out.println("Student added successfully!");
            String choice;
            while (true) {
                System.out.print("Do you want to add another student? (y/n): ");
                choice = scanner.nextLine().trim();

                if (choice.equalsIgnoreCase("y")) {
                    break;
                } else if (choice.equalsIgnoreCase("n")) {
                    System.out.println("Stopped adding students.");
                    return;
                } else {
                    System.out.println("Invalid input. Please enter only 'y' or 'n'.");
                }
            }
        }
    }

    // Print all students
    public void printListStudent(ArrayList<student> studentList) {
        if (studentList.isEmpty()) {
            System.out.println("No students in the list!");
            return;
        }

        System.out.println("\n=== STUDENT LIST ===");
        System.out.println("Total students: " + studentList.size());
        for (int i = 0; i < studentList.size(); i++) {
            System.out.println("\nStudent " + (i + 1) + ":");
            studentList.get(i).displayStudent();
        }
    }

    // Classify students (this is already done in Student class, but we can display statistics)
    public void displayClassificationStatistics(ArrayList<student> studentList) {
        if (studentList.isEmpty()) {
            System.out.println("No students in the list!");
            return;
        }

        int excellent = 0, good = 0, average = 0, belowAverage = 0, poor = 0;

        for (student student : studentList) {
            switch (student.getClassification()) {
                case "Excellent":
                    excellent++;
                    break;
                case "Good":
                    good++;
                    break;
                case "Average":
                    average++;
                    break;
                case "Below Average":
                    belowAverage++;
                    break;
                case "Poor":
                    poor++;
                    break;
            }
        }

        System.out.println("\n=== CLASSIFICATION STATISTICS ===");
        System.out.println("Excellent: " + excellent + " students");
        System.out.println("Good: " + good + " students");
        System.out.println("Average: " + average + " students");
        System.out.println("Below Average: " + belowAverage + " students");
        System.out.println("Poor: " + poor + " students");
    }

    // Find and display students by classification
    public void findStudentsByClassification(ArrayList<student> studentList) {
        if (studentList.isEmpty()) {
            System.out.println("No students in the list!");
            return;
        }

        System.out.println("\n=== FIND STUDENTS BY CLASSIFICATION ===");
        System.out.println("Available classifications: Excellent, Good, Average, Below Average, Poor");
        System.out.print("Enter classification to search: ");
        String searchClassification;
        while (true) {
            System.out.print("Enter classification to search: ");
            searchClassification = scanner.nextLine().trim();

            if (searchClassification.equalsIgnoreCase("Excellent") ||
                    searchClassification.equalsIgnoreCase("Good") ||
                    searchClassification.equalsIgnoreCase("Average") ||
                    searchClassification.equalsIgnoreCase("Below Average") ||
                    searchClassification.equalsIgnoreCase("Poor")) {
                break;
            } else {
                System.out.println("Invalid classification! Please enter one of the following:");
                System.out.println("Excellent, Good, Average, Below Average, Poor");
            }
        }

        boolean found = false;
        System.out.println("\nStudents with classification '" + searchClassification + "':");

        for (student student : studentList) {
            if (student.getClassification().equalsIgnoreCase(searchClassification)) {
                student.displayStudent();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No students found with classification: " + searchClassification);
        }
    }
    public void findStudents(ArrayList<student> studentList) {
        if (studentList.isEmpty()) {
            System.out.println("No students in the list!");
            return;
        }

        System.out.println("\n=== FIND STUDENT BY ID ===");
        System.out.print("Enter ID to search: ");
        String searchID = scanner.nextLine().trim();

        boolean found = false;
        for (student s : studentList) {
            if (s.getStudentID().equalsIgnoreCase(searchID)) {
                System.out.println("\n--- Student---");
                s.displayStudent();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No student found with ID: " + searchID);
        }
    }
    public void findAndDeleteStudents(ArrayList<student> studentList) {
        if (studentList.isEmpty()) {
            System.out.println("No students in the list!");
            return;
        }

        System.out.println("\n=== FIND AND DELETE STUDENT BY ID ===");
        System.out.print("Enter ID to delete: ");
        String searchID = scanner.nextLine().trim();

        boolean found = false;
        for (int i = 0; i < studentList.size(); i++) {
            student s = studentList.get(i);
            if (s.getStudentID().equalsIgnoreCase(searchID)) {
                System.out.println("\n--- Student---");
                s.displayStudent();

                // Xác nhận xóa
                System.out.print("Are you sure you want to delete this student? (y/n): ");
                String choice = scanner.nextLine().trim();
                if (choice.equalsIgnoreCase("y")) {
                    studentList.remove(i);
                    System.out.println(" Student deleted successfully!");
                } else {
                    System.out.println("Deletion cancelled.");
                }

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println(" No student found with ID: " + searchID);
        }
    }

}