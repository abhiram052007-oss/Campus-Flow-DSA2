package controller;

import java.util.Scanner;

import main.Main;
import service.FacultyService;

public class FacultyController {

    private FacultyService facultyService;
    private Scanner sc;

    public FacultyController() {
        facultyService = new FacultyService();
        sc = Main.sc;
    }

    public void facultyMenu() {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("        FACULTY PANEL");
            System.out.println("================================");
            System.out.println("1. Academic");
            System.out.println("2. Communication");
            System.out.println("3. Campus");
            System.out.println("4. Logout");
            System.out.print("\nChoice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

            case 1:
                academicMenu();
                break;

            case 2:
                communicationMenu();
                break;

            case 3:
                campusMenu();
                break;

            case 4:
                System.out.println("\nLogging Out...");
                break;

            default:
                System.out.println("\nInvalid Choice!");
            }

        } while (choice != 4);

    }

    private void academicMenu() {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("          ACADEMIC");
            System.out.println("================================");
            System.out.println("1. View Teaching Assignments");
            System.out.println("2. View Enrolled Students");
            System.out.println("3. View Teaching Timetable");
            System.out.println("4. View Assigned Resource");
            System.out.println("5. Back");
            System.out.print("\nChoice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

            case 1:
                facultyService.viewTeachingAssignments();
                break;

            case 2:
                facultyService.viewEnrolledStudents();
                break;

            case 3:
                facultyService.viewTeachingTimetable();
                break;

            case 4:
                facultyService.viewAssignedResource();
                break;

            case 5:
                break;

            default:
                System.out.println("\nInvalid Choice!");
            }

        } while (choice != 5);

    }

    private void communicationMenu() {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("       COMMUNICATION");
            System.out.println("================================");
            System.out.println("1. Post Announcement");
            System.out.println("2. View Posted Announcements");
            System.out.println("3. Edit Announcement");
            System.out.println("4. Delete Announcement");
            System.out.println("5. Back");
            System.out.print("\nChoice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

            case 1:
                facultyService.postAnnouncement();
                break;

            case 2:
                facultyService.viewPostedAnnouncements();
                break;

            case 3:
                facultyService.editAnnouncement();
                break;

            case 4:
                facultyService.deleteAnnouncement();
                break;

            case 5:
                break;

            default:
                System.out.println("\nInvalid Choice!");
            }

        } while (choice != 5);

    }

    private void campusMenu() {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("            CAMPUS");
            System.out.println("================================");
            System.out.println("1. Navigate To Assigned Resource");
            System.out.println("2. Back");
            System.out.print("\nChoice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

            case 1:
                facultyService.navigateToAssignedResource();
                break;

            case 2:
                break;

            default:
                System.out.println("\nInvalid Choice!");
            }

        } while (choice != 2);

    }

}
