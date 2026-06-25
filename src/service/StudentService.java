package service;

import java.util.ArrayList;
import java.util.Scanner;

import main.Main;
import model.Course;
import model.Faculty;
import model.TeachingAssignment;
import model.Student;

public class StudentService {

    private static ArrayList<Student> students = new ArrayList<>();
    private Scanner sc;
    private AcademicService academicService;
    private FacultyService facultyService;
    private CourseRegistrationService courseRegistrationService;
    private MaintenanceService maintenanceService;
    private NavigationService navigationService;
    private AnnouncementService announcementService;
    private TimetableService timetableService;

    public StudentService() {

        sc = Main.sc;
        academicService = new AcademicService();
        facultyService = new FacultyService();
        courseRegistrationService = new CourseRegistrationService();
        maintenanceService = new MaintenanceService();
        navigationService = new NavigationService();
        announcementService = new AnnouncementService();
        timetableService = new TimetableService();

    }

    public void manageStudents() {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("      STUDENT MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Display Students");
            System.out.println("6. Back");

            System.out.print("\nChoice : ");
            choice = Integer.parseInt(sc.nextLine());

            switch(choice) {

            case 1:
                addStudent();
                break;

            case 2:
                searchStudent();
                break;

            case 3:
                updateStudent();
                break;

            case 4:
                deleteStudent();
                break;

            case 5:
                displayStudents();
                break;

            case 6:
                break;

            default:
                System.out.println("Invalid Choice.");

            }

        } while(choice != 6);

    }

    public void addStudent() {

        System.out.println("\n========== ADD STUDENT ==========");

        System.out.print("Student ID : ");
        String id = sc.nextLine();

        if(findStudent(id) != null) {

            System.out.println("Student already exists.");
            return;

        }

        System.out.print("Name : ");
        String name = sc.nextLine();

        System.out.print("Department : ");
        String department = sc.nextLine();

        System.out.print("Year : ");
        int year = Integer.parseInt(sc.nextLine());

        System.out.print("Section : ");
        String section = sc.nextLine();

        Student student = new Student(id, name, department, year, section);

        students.add(student);

        System.out.println("\nStudent Added Successfully.");

    }

    public void searchStudent() {

        System.out.println("\n========== SEARCH STUDENT ==========");

        System.out.print("Enter Student ID : ");

        String id = sc.nextLine();

        Student student = findStudent(id);

        if(student == null) {

            System.out.println("Student Not Found.");

        }

        else {

            System.out.println("\nStudent Details");
            System.out.println("----------------------------------------------");
            System.out.println(student);

        }

    }

    public void updateStudent() {

        System.out.println("\n========== UPDATE STUDENT ==========");

        System.out.print("Enter Student ID : ");

        String id = sc.nextLine();

        Student student = findStudent(id);

        if(student == null) {

            System.out.println("Student Not Found.");
            return;

        }

        System.out.print("New Name : ");
        student.setName(sc.nextLine());

        System.out.print("New Department : ");
        student.setDepartment(sc.nextLine());

        System.out.print("New Year : ");
        student.setYear(Integer.parseInt(sc.nextLine()));

        System.out.print("New Section : ");
        student.setSection(sc.nextLine());

        System.out.println("Student Updated Successfully.");

    }

    public void deleteStudent() {

        System.out.println("\n========== DELETE STUDENT ==========");

        System.out.print("Enter Student ID : ");

        String id = sc.nextLine();

        Student student = findStudent(id);

        if(student == null) {

            System.out.println("Student Not Found.");
            return;

        }

        students.remove(student);

        System.out.println("Student Deleted Successfully.");

    }

    public void displayStudents() {

        System.out.println("\n========== STUDENT LIST ==========");

        if(students.isEmpty()) {

            System.out.println("No Students Available.");
            return;

        }

        System.out.printf("%-12s %-20s %-10s %-6s %-8s\n",
                "ID","NAME","DEPT","YEAR","SECTION");

        System.out.println("---------------------------------------------------------------");

        for(Student student : students) {

            System.out.println(student);

        }

    }

    public Student findStudent(String id) {

        for(Student student : students) {

            if(student.getStudentId().equals(id)) {

                return student;

            }

        }

        return null;

    }

    public ArrayList<Student> getStudents() {

        return students;

    }

    public void viewSemesterCourseOfferings() {

        System.out.println("\n========== SEMESTER COURSE OFFERINGS ==========");

        if (academicService.getCourses().isEmpty()) {
            System.out.println("No Courses Available.");
            return;
        }

        for (Course course : academicService.getCourses()) {
            System.out.println(course);
        }

    }

    public void viewAvailableFaculty() {

        facultyService.displayFaculty();

    }

    public void enrollInCourses() {

        System.out.println("\n========== ENROLL IN COURSE ==========");

        if (!CourseRegistrationService.isRegistrationOpen()) {
            System.out.println("Course Registration is currently closed.");
            return;
        }

        System.out.print("Student ID : ");
        Student student = findStudent(sc.nextLine());

        if (student == null) {
            System.out.println("Student Not Found.");
            return;
        }

        System.out.print("Course Code : ");
        Course course = academicService.findCourse(sc.nextLine());

        if (course == null) {
            System.out.println("Course Not Found.");
            return;
        }

        System.out.print("Faculty ID : ");
        Faculty faculty = facultyService.findFaculty(sc.nextLine());

        if (faculty == null) {
            System.out.println("Faculty Not Found.");
            return;
        }

        courseRegistrationService.registerCourse(student, course, faculty);

    }

    public void viewEnrolledCourses() {

        System.out.println("\n========== VIEW ENROLLED COURSES ==========");

        System.out.print("Student ID : ");
        Student student = findStudent(sc.nextLine());

        if (student == null) {
            System.out.println("Student Not Found.");
            return;
        }

        courseRegistrationService.viewEnrolledCourses(student);

    }

    public void viewCourseTimetable() {

        timetableService.generateTimetable(academicService.getAssignments());
        timetableService.viewTimetable();

    }

    public void searchCampusFacilities() {

        navigationService.searchCampusFacilities();

    }

    public void navigateToResource() {

        navigationService.navigateToResource();

    }

    public void raiseMaintenanceRequest() {

        maintenanceService.raiseRequest();

    }

    public void trackMaintenanceRequest() {

        maintenanceService.viewRequests();

    }

    public void viewAnnouncements() {

        announcementService.viewAnnouncements();

    }

    public void viewTeachingAssignmentsForCourse(String courseCode) {

        for (TeachingAssignment assignment : academicService.getAssignments()) {
            if (assignment.getCourse().getCourseCode().equalsIgnoreCase(courseCode)) {
                System.out.println(assignment);
            }
        }

    }

}
