package service;

import java.util.ArrayList;
import java.util.Scanner;

import main.Main;
import model.Enrollment;
import model.Faculty;
import model.TeachingAssignment;

public class FacultyService {

    private static ArrayList<Faculty> faculties = new ArrayList<>();
    private Scanner sc;
    private AcademicService academicService;
    private AnnouncementService announcementService;
    private CourseRegistrationService courseRegistrationService;
    private NavigationService navigationService;
    private TimetableService timetableService;

    public FacultyService() {

        sc = Main.sc;
        academicService = new AcademicService();
        announcementService = new AnnouncementService();
        courseRegistrationService = new CourseRegistrationService();
        navigationService = new NavigationService();
        timetableService = new TimetableService();

    }

    public void manageFaculty() {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("      FACULTY MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. Add Faculty");
            System.out.println("2. Search Faculty");
            System.out.println("3. Update Faculty");
            System.out.println("4. Delete Faculty");
            System.out.println("5. Display Faculty");
            System.out.println("6. Back");

            System.out.print("\nChoice : ");
            choice = Integer.parseInt(sc.nextLine());

            switch(choice) {

            case 1:
                addFaculty();
                break;

            case 2:
                searchFaculty();
                break;

            case 3:
                updateFaculty();
                break;

            case 4:
                deleteFaculty();
                break;

            case 5:
                displayFaculty();
                break;

            case 6:
                break;

            default:
                System.out.println("Invalid Choice.");

            }

        } while(choice != 6);

    }

    public void addFaculty() {

        System.out.println("\n========== ADD FACULTY ==========");

        System.out.print("Faculty ID : ");
        String id = sc.nextLine();

        if(findFaculty(id) != null) {

            System.out.println("Faculty already exists.");
            return;

        }

        System.out.print("Name : ");
        String name = sc.nextLine();

        System.out.print("Department : ");
        String department = sc.nextLine();

        System.out.print("Designation : ");
        String designation = sc.nextLine();

        System.out.print("Specialization : ");
        String specialization = sc.nextLine();

        Faculty faculty = new Faculty(id, name, department, designation, specialization);

        faculties.add(faculty);

        System.out.println("\nFaculty Added Successfully.");

    }

    public void searchFaculty() {

        System.out.println("\n========== SEARCH FACULTY ==========");

        System.out.print("Enter Faculty ID : ");
        String id = sc.nextLine();

        Faculty faculty = findFaculty(id);

        if(faculty == null) {

            System.out.println("Faculty Not Found.");

        }

        else {

            System.out.println("\nFaculty Details");
            System.out.println("-----------------------------------------------");
            System.out.println(faculty);

        }

    }

    public void updateFaculty() {

        System.out.println("\n========== UPDATE FACULTY ==========");

        System.out.print("Enter Faculty ID : ");
        String id = sc.nextLine();

        Faculty faculty = findFaculty(id);

        if(faculty == null) {

            System.out.println("Faculty Not Found.");
            return;

        }

        System.out.print("New Name : ");
        faculty.setName(sc.nextLine());

        System.out.print("New Department : ");
        faculty.setDepartment(sc.nextLine());

        System.out.print("New Designation : ");
        faculty.setDesignation(sc.nextLine());

        System.out.print("New Specialization : ");
        faculty.setSpecialization(sc.nextLine());

        System.out.println("Faculty Updated Successfully.");

    }

    public void deleteFaculty() {

        System.out.println("\n========== DELETE FACULTY ==========");

        System.out.print("Enter Faculty ID : ");
        String id = sc.nextLine();

        Faculty faculty = findFaculty(id);

        if(faculty == null) {

            System.out.println("Faculty Not Found.");
            return;

        }

        faculties.remove(faculty);

        System.out.println("Faculty Deleted Successfully.");

    }

    public void displayFaculty() {

        System.out.println("\n========== FACULTY LIST ==========");

        if(faculties.isEmpty()) {

            System.out.println("No Faculty Available.");
            return;

        }

        System.out.printf("%-12s %-20s %-12s %-15s %-20s\n",
                "ID","NAME","DEPARTMENT","DESIGNATION","SPECIALIZATION");

        System.out.println("---------------------------------------------------------------------------------------");

        for(Faculty faculty : faculties) {

            System.out.println(faculty);

        }

    }

    public Faculty findFaculty(String id) {

        for(Faculty faculty : faculties) {

            if(faculty.getFacultyId().equals(id)) {

                return faculty;

            }

        }

        return null;

    }

    public ArrayList<Faculty> getFaculties() {

        return faculties;

    }

    public void viewTeachingAssignments() {

        System.out.println("\n========== TEACHING ASSIGNMENTS ==========");

        boolean found = false;

        for (TeachingAssignment assignment : academicService.getAssignments()) {
            System.out.println(assignment);
            found = true;
        }

        if (!found) {
            System.out.println("No Teaching Assignments Available.");
        }

    }

    public void viewEnrolledStudents() {

        System.out.println("\n========== ENROLLED STUDENTS ==========");

        boolean found = false;

        for (Enrollment enrollment : courseRegistrationService.getEnrollments()) {
            System.out.println(enrollment);
            found = true;
        }

        if (!found) {
            System.out.println("No Enrolled Students Available.");
        }

    }

    public void viewTeachingTimetable() {

        timetableService.generateTimetable(academicService.getAssignments());
        timetableService.viewTimetable();

    }

    public void viewAssignedResource() {

        System.out.println("\n========== ASSIGNED RESOURCES ==========");

        boolean found = false;

        for (TeachingAssignment assignment : academicService.getAssignments()) {
            System.out.println(assignment.getFaculty().getName() + " -> "
                    + assignment.getResource().getResourceId() + " ("
                    + assignment.getResource().getBuildingName() + ")");
            found = true;
        }

        if (!found) {
            System.out.println("No Assigned Resources Available.");
        }

    }

    public void postAnnouncement() {

        announcementService.postAnnouncement();

    }

    public void viewPostedAnnouncements() {

        announcementService.viewPostedAnnouncements();

    }

    public void editAnnouncement() {

        announcementService.editAnnouncement();

    }

    public void deleteAnnouncement() {

        announcementService.deleteAnnouncement();

    }

    public void navigateToAssignedResource() {

        navigationService.navigateToResource();

    }

}
