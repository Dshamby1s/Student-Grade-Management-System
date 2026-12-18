package GradeManagagementProject;

import java.util.Scanner;

public class StudentGradeManagementSystem {

    // Maximum number of students
    static final int MAX_STUDENTS = 50;

    // Parallel 1D arrays
    static String[] studentNames = new String[MAX_STUDENTS];
    static int[] studentGrades = new int[MAX_STUDENTS];

    // Number of students currently stored
    static int studentCount = 0;

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        System.out.println("Welcome to Student Grade Management System!");

        do {
            displayMenu();

            choice = getIntegerInput("Enter your choice: ");

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    findStudent();
                    break;

                case 4:
                    calculateAverage();
                    break;

                case 5:
                    findHighestAndLowest();
                    break;

                case 6:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice! Please select 1-6.");
            }

            System.out.println();

        } while (choice != 6);

        input.close();
    }

    // Displays the main menu
    public static void displayMenu() {

        System.out.println("========== MAIN MENU ==========");
        System.out.println("1. Add Student and Grade");
        System.out.println("2. Display All Students and Grades");
        System.out.println("3. Find a Student's Grade");
        System.out.println("4. Calculate Class Average");
        System.out.println("5. Find Highest and Lowest Grades");
        System.out.println("6. Exit");
        System.out.println("===============================");
    }

    // Gets a valid integer from the user
    public static int getIntegerInput(String message) {

        while (true) {

            System.out.print(message);

            if (input.hasNextInt()) {
                int number = input.nextInt();
                input.nextLine();
                return number;
            } else {
                System.out.println("Invalid input! Please enter a number.");
                input.nextLine();
            }
        }
    }

    // Adds a new student and grade
    public static void addStudent() {

        if (studentCount >= MAX_STUDENTS) {
            System.out.println("Student limit reached! Maximum is 50.");
            return;
        }

        System.out.print("Enter student name: ");
        String name = input.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Student name cannot be empty.");
            return;
        }

        int grade;

        while (true) {

            grade = getIntegerInput("Enter student grade (0-100): ");

            if (grade >= 0 && grade <= 100) {
                break;
            }

            System.out.println(
                "Invalid grade! Please enter a value between 0 and 100."
            );
        }

        studentNames[studentCount] = name;
        studentGrades[studentCount] = grade;

        studentCount++;

        System.out.println("Student added successfully!");
    }

    // Displays all stored students and grades
    public static void displayStudents() {

        if (studentCount == 0) {
            System.out.println("No students have been added yet.");
            return;
        }

        System.out.println("\nList of Students and Grades:");

        for (int i = 0; i < studentCount; i++) {

            System.out.println(
                studentNames[i] + " - " + studentGrades[i]
            );
        }
    }

    // Search for a student by name
    public static void findStudent() {

        if (studentCount == 0) {
            System.out.println("No students available to search.");
            return;
        }

        System.out.print("Enter student name to search: ");
        String searchName = input.nextLine().trim();

        for (int i = 0; i < studentCount; i++) {

            if (studentNames[i].equalsIgnoreCase(searchName)) {

                System.out.println(
                    studentNames[i] + "'s Grade: " + studentGrades[i]
                );

                return;
            }
        }

        System.out.println("Student not found.");
    }

    // Get the class average
    public static void calculateAverage() {

        if (studentCount == 0) {
            System.out.println("No grades available to calculate.");
            return;
        }

        int total = 0;

        for (int i = 0; i < studentCount; i++) {
            total += studentGrades[i];
        }

        double average = (double) total / studentCount;

        System.out.printf("Class Average: %.2f%n", average);
    }

    // Finds the students with the highest and lowest grades
    public static void findHighestAndLowest() {

        if (studentCount == 0) {
            System.out.println("No grades available to analyze.");
            return;
        }

        int highestIndex = 0;
        int lowestIndex = 0;

        for (int i = 1; i < studentCount; i++) {

            if (studentGrades[i] > studentGrades[highestIndex]) {
                highestIndex = i;
            }

            if (studentGrades[i] < studentGrades[lowestIndex]) {
                lowestIndex = i;
            }
        }

        System.out.println(
            "Highest Grade: " + studentNames[highestIndex]
            + " - " + studentGrades[highestIndex]
        );

        System.out.println(
            "Lowest Grade: " + studentNames[lowestIndex]
            + " - " + studentGrades[lowestIndex]
        );
    }
}