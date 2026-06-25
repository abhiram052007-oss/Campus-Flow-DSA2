package service;

import java.util.ArrayList;
import java.util.Scanner;

import main.Main;
import model.Course;
import model.Faculty;
import model.TeachingAssignment;

public class AcademicService {

    private static ArrayList<Course> courses = new ArrayList<>();
    private static ArrayList<TeachingAssignment> assignments = new ArrayList<>();

    private Scanner sc;

    public AcademicService() {

        sc = Main.sc;

    }

    public void manageCourses() {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("       COURSE MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. Add Course");
            System.out.println("2. Search Course");
            System.out.println("3. Update Course");
            System.out.println("4. Delete Course");
            System.out.println("5. Display Courses");
            System.out.println("6. Back");

            System.out.print("\nChoice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch(choice) {

            case 1:
                addCourse();
                break;

            case 2:
                searchCourse();
                break;

            case 3:
                updateCourse();
                break;

            case 4:
                deleteCourse();
                break;

            case 5:
                displayCourses();
                break;

            case 6:
                break;

            default:
                System.out.println("Invalid Choice.");

            }

        } while(choice != 6);

    }

    private void addCourse() {

        System.out.print("\nCourse Code : ");
        String code = sc.nextLine();

        if(findCourse(code) != null) {

            System.out.println("Course Already Exists.");
            return;

        }

        System.out.print("Course Name : ");
        String name = sc.nextLine();

        System.out.print("Credits : ");
        int credits = Integer.parseInt(sc.nextLine());

        System.out.print("Department : ");
        String department = sc.nextLine();

        System.out.print("Semester : ");
        int semester = Integer.parseInt(sc.nextLine());

        courses.add(new Course(code, name, credits, department, semester));

        System.out.println("Course Added Successfully.");

    }

    private void searchCourse() {

        System.out.print("\nEnter Course Code : ");

        Course course = findCourse(sc.nextLine());

        if(course == null)

            System.out.println("Course Not Found.");

        else

            System.out.println(course);

    }

    private void updateCourse() {

        System.out.print("\nEnter Course Code : ");

        Course course = findCourse(sc.nextLine());

        if(course == null) {

            System.out.println("Course Not Found.");
            return;

        }

        System.out.print("New Course Name : ");
        course.setCourseName(sc.nextLine());

        System.out.print("Credits : ");
        course.setCredits(Integer.parseInt(sc.nextLine()));

        System.out.print("Department : ");
        course.setDepartment(sc.nextLine());

        System.out.print("Semester : ");
        course.setSemester(Integer.parseInt(sc.nextLine()));

        System.out.println("Course Updated Successfully.");

    }

    private void deleteCourse() {

        System.out.print("\nEnter Course Code : ");

        Course course = findCourse(sc.nextLine());

        if(course == null) {

            System.out.println("Course Not Found.");
            return;

        }

        courses.remove(course);

        System.out.println("Course Deleted Successfully.");

    }

    private void displayCourses() {

        if(courses.isEmpty()) {

            System.out.println("\nNo Courses Available.");
            return;

        }

        System.out.printf("%-10s %-25s %-8s %-15s %-10s\n",
                "CODE","COURSE","CREDITS","DEPARTMENT","SEM");

        System.out.println("---------------------------------------------------------------------");

        for(Course course : courses)

            System.out.println(course);

    }

    public Course findCourse(String code) {

        for(Course course : courses)

            if(course.getCourseCode().equalsIgnoreCase(code))

                return course;

        return null;

    }

    public void assignFacultyToCourse(Faculty faculty, Course course, TeachingAssignment assignment) {

        assignments.add(assignment);

        System.out.println("Faculty Assigned Successfully.");

    }

    public ArrayList<Course> getCourses() {

        return courses;

    }

    public ArrayList<TeachingAssignment> getAssignments() {

        return assignments;

    }

}
