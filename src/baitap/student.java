package baitap;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class student {
    Scanner sn = new Scanner(System.in);
    String studentID;
    String firstName;
    String lastName;
    String gender;
    Date dateBirthday;
    float score;
    String classification;

    // Classification method
    public String classification(float score) {
        if (score >= 8.5) {
            return "Excellent";
        } else if (score >= 7.0) {
            return "Good";
        } else if (score >= 5.5) {
            return "Average";
        } else if (score >= 4.0) {
            return "Below Average";
        } else {
            return "Poor";
        }
    }

    // Input student information with validation
    public void insertStudent(ArrayList<student> studentList) {
        while (true) {
            System.out.print("Enter student ID: ");
            String id = sn.nextLine().trim();

            boolean exists = false;
            for (student s : studentList) {
                if (s.getStudentID().equalsIgnoreCase(id)) {
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                this.studentID = id;
                break;
            } else {
                System.out.println("ID already exists. Please enter a different one.");
            }
        }

        System.out.print("Enter first name: ");
        this.firstName = sn.nextLine();

        System.out.print("Enter last name: ");
        this.lastName = sn.nextLine();
        while (true) {
            System.out.print("Enter gender (Male/Female): ");
            this.gender = sn.nextLine().trim();

            if (gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("Female")) {
                break;
            }
            System.out.println("Invalid input. Please enter 'Male' or 'Female'.");
        }
        // Date input with validation
        while (true) {
            System.out.print("Enter birthday (dd/MM/yyyy): ");
            String input = sn.nextLine();
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            sdf.setLenient(false); // Strict date validation
            try {
                this.dateBirthday = sdf.parse(input);
                break;
            } catch (ParseException e) {
                System.out.println("Invalid date format! Please enter in dd/MM/yyyy format.");
            }
        }

        // Score input with validation
        while (true) {
            System.out.print("Enter score (0-10): ");
            try {
                this.score = Float.parseFloat(sn.nextLine());
                if (this.score >= 0 && this.score <= 10) {
                    break;
                } else {
                    System.out.println("Score must be between 0 and 10!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid score! Please enter a number.");
            }
        }

        this.classification = classification(this.score);
    }

    // Display student information
    public void displayStudent() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("Student ID: " + this.studentID);
        System.out.println("Name: " + this.firstName + " " + this.lastName);
        System.out.println("Gender: " + this. gender);
        System.out.println("Birthday: " + sdf.format(this.dateBirthday));
        System.out.println("Score: " + this.score);
        System.out.println("Classification: " + this.classification);
        System.out.println("---------------------------");
    }

    // Getters
    public String getStudentID() {
        return studentID;
    }

    public String getClassification() {
        return classification;
    }

}