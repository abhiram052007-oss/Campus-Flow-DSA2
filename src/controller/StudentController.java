package controller;

import java.util.Scanner;

import main.Main;
import service.StudentService;

public class StudentController {

    private StudentService studentService;
    private Scanner sc;

    public StudentController() {
        studentService = new StudentService();
        sc = Main.sc;
    }

    public void studentMenu() {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("         STUDENT PANEL");
            System.out.println("================================");
            System.out.println("1. Academic");
            System.out.println("2. Campus");
            System.out.println("3. Services");
            System.out.println("4. Information");
            System.out.println("5. Logout");
            System.out.print("\nChoice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

            case 1:
                academicMenu();
                break;

            case 2:
                campusMenu();
                break;

            case 3:
                serviceMenu();
                break;

            case 4:
                informationMenu();
                break;

            case 5:
                System.out.println("\nLogging Out...");
                break;

            default:
                System.out.println("\nInvalid Choice!");
            }

        } while (choice != 5);

    }

    private void academicMenu() {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("          ACADEMIC");
            System.out.println("================================");
            System.out.println("1. View Semester Course Offerings");
            System.out.println("2. View Available Faculty");
            System.out.println("3. Enroll in Courses");
            System.out.println("4. View Enrolled Courses");
            System.out.println("5. View Course Timetable");
            System.out.println("6. Back");
            System.out.print("\nChoice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

            case 1:
                studentService.viewSemesterCourseOfferings();
                break;

            case 2:
                studentService.viewAvailableFaculty();
                break;

            case 3:
                studentService.enrollInCourses();
                break;

            case 4:
                studentService.viewEnrolledCourses();
                break;

            case 5:
                studentService.viewCourseTimetable();
                break;

            case 6:
                break;

            default:
                System.out.println("\nInvalid Choice!");
            }

        } while (choice != 6);

    }

    private void campusMenu() {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("            CAMPUS");
            System.out.println("================================");
            System.out.println("1. Search Campus Facilities");
            System.out.println("2. Navigate To Resource");
            System.out.println("3. Back");
            System.out.print("\nChoice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

            case 1:
                studentService.searchCampusFacilities();
                break;

            case 2:
                studentService.navigateToResource();
                break;

            case 3:
                break;

            default:
                System.out.println("\nInvalid Choice!");
            }

        } while (choice != 3);

    }

    private void serviceMenu() {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("           SERVICES");
            System.out.println("================================");
            System.out.println("1. Raise Maintenance Request");
            System.out.println("2. Track Maintenance Request");
            System.out.println("3. Back");
            System.out.print("\nChoice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

            case 1:
                studentService.raiseMaintenanceRequest();
                break;

            case 2:
                studentService.trackMaintenanceRequest();
                break;

            case 3:
                break;

            default:
                System.out.println("\nInvalid Choice!");
            }

        } while (choice != 3);

    }

    private void informationMenu() {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("         INFORMATION");
            System.out.println("================================");
            System.out.println("1. View Announcements");
            System.out.println("2. Back");
            System.out.print("\nChoice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

            case 1:
                studentService.viewAnnouncements();
                break;

            case 2:
                break;

            default:
                System.out.println("\nInvalid Choice!");
            }

        } while (choice != 2);

    }

}
