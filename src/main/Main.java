package main;

import java.util.Scanner;

import controller.AdminController;
import controller.FacultyController;
import controller.StudentController;

public class Main {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        AdminController adminController = new AdminController();
        FacultyController facultyController = new FacultyController();
        StudentController studentController = new StudentController();

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("          CAMPUSFLOW");
            System.out.println("================================");
            System.out.println("1. Admin");
            System.out.println("2. Faculty");
            System.out.println("3. Student");
            System.out.println("4. Exit");
            System.out.print("\nChoice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

            case 1:
                adminController.adminMenu();
                break;

            case 2:
                facultyController.facultyMenu();
                break;

            case 3:
                studentController.studentMenu();
                break;

            case 4:
                System.out.println("\nThank you for using CampusFlow.");
                break;

            default:
                System.out.println("\nInvalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
