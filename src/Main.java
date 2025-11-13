import baitap.processing;
import baitap.student;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    ArrayList<student> studentList = new ArrayList<>();
    processing processing = new processing();
    Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        while (true) {
            System.out.println("\n=== STUDENT MANAGEMENT SYSTEM ===");
            System.out.println("1. Add one or more students");
            System.out.println("2. Display all students");
            System.out.println("3. Show classification statistics");
            System.out.println("4. Find students by classification");
            System.out.println("5. Find student");
            System.out.println("6. Find and delete student");
            System.out.println("0. Exit");
            System.out.print("Choose an option (1-8): ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    processing.insertListStudent(studentList);
                    break;
                case "2":
                    processing.printListStudent(studentList);
                    break;
                case "3":
                    processing.displayClassificationStatistics(studentList);
                    break;
                case "4":
                    processing.findStudentsByClassification(studentList);
                    break;
                case "5":
                    processing.findStudents(studentList);
                    break;
                case "6":
                    processing.findAndDeleteStudents(studentList);
                    break;
                case "0":
                    System.out.println("Thank you for using the system. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice! Please choose 1-5.");
            }
        }
    }

    static void main() {
        Main manager = new Main();
        manager.showMenu();
    }
}