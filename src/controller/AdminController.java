package controller;

import java.util.Scanner;

import main.Main;
import service.AdminService;

public class AdminController {

    private AdminService adminService;
    private Scanner sc;

    public AdminController() {
        adminService = new AdminService();
        sc = Main.sc;
    }

    public void adminMenu() {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("         ADMIN PANEL");
            System.out.println("================================");
            System.out.println("1. User Management");
            System.out.println("2. Resource Management");
            System.out.println("3. Academic Management");
            System.out.println("4. Service Management");
            System.out.println("5. Reports & Analytics");
            System.out.println("6. Logout");
            System.out.print("\nChoice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

            case 1:
                userManagementMenu();
                break;

            case 2:
                resourceManagementMenu();
                break;

            case 3:
                academicManagementMenu();
                break;

            case 4:
                serviceManagementMenu();
                break;

            case 5:
                reportsMenu();
                break;

            case 6:
                System.out.println("\nLogging Out...");
                break;

            default:
                System.out.println("\nInvalid Choice!");
            }

        } while (choice != 6);

    }

    private void userManagementMenu() {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("       USER MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. Manage Students");
            System.out.println("2. Manage Faculty");
            System.out.println("3. Back");
            System.out.print("\nChoice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

            case 1:
                adminService.manageStudents();
                break;

            case 2:
                adminService.manageFaculty();
                break;

            case 3:
                break;

            default:
                System.out.println("\nInvalid Choice!");
            }

        } while (choice != 3);

    }

    private void resourceManagementMenu() {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("     RESOURCE MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. Manage Buildings");
            System.out.println("2. Manage Resources");
            System.out.println("3. Back");
            System.out.print("\nChoice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

            case 1:
                adminService.manageBuildings();
                break;

            case 2:
                adminService.manageResources();
                break;

            case 3:
                break;

            default:
                System.out.println("\nInvalid Choice!");
            }

        } while (choice != 3);

    }

    private void academicManagementMenu() {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("     ACADEMIC MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. Manage Courses");
            System.out.println("2. Assign Faculty to Courses");
            System.out.println("3. Open Course Registration");
            System.out.println("4. View Student Enrollments");
            System.out.println("5. Generate Timetable");
            System.out.println("6. Assign Resources");
            System.out.println("7. Reallocate Resources");
            System.out.println("8. Back");
            System.out.print("\nChoice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

            case 1:
                adminService.manageCourses();
                break;

            case 2:
                adminService.assignFacultyToCourse();
                break;

            case 3:
                adminService.openCourseRegistration();
                break;

            case 4:
                adminService.viewStudentEnrollments();
                break;

            case 5:
                adminService.generateTimetable();
                break;

            case 6:
                adminService.assignResources();
                break;

            case 7:
                adminService.reallocateResources();
                break;

            case 8:
                break;

            default:
                System.out.println("\nInvalid Choice!");
            }

        } while (choice != 8);

    }

    private void serviceManagementMenu() {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("     SERVICE MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. View Maintenance Requests");
            System.out.println("2. Update Request Status");
            System.out.println("3. Back");
            System.out.print("\nChoice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

            case 1:
                adminService.viewMaintenanceRequests();
                break;

            case 2:
                adminService.updateMaintenanceStatus();
                break;

            case 3:
                break;

            default:
                System.out.println("\nInvalid Choice!");
            }

        } while (choice != 3);

    }

    private void reportsMenu() {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("      REPORTS & ANALYTICS");
            System.out.println("================================");
            System.out.println("1. Classroom Utilization");
            System.out.println("2. Faculty Workload");
            System.out.println("3. Campus Resource Usage");
            System.out.println("4. Generate Reports");
            System.out.println("5. Back");
            System.out.print("\nChoice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

            case 1:
                adminService.viewClassroomUtilization();
                break;

            case 2:
                adminService.viewFacultyWorkload();
                break;

            case 3:
                adminService.viewCampusResourceUsage();
                break;

            case 4:
                adminService.generateReports();
                break;

            case 5:
                break;

            default:
                System.out.println("\nInvalid Choice!");
            }

        } while (choice != 5);

    }

}
