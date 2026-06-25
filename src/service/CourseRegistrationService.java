package service;

import java.util.ArrayList;
import java.util.Scanner;

import main.Main;
import model.Course;
import model.Enrollment;
import model.Faculty;
import model.Student;

public class CourseRegistrationService {

    private static ArrayList<Enrollment> enrollments = new ArrayList<>();
    private static boolean registrationOpen = false;
    private Scanner sc;

    public CourseRegistrationService() {

        sc = Main.sc;

    }

    public static boolean isRegistrationOpen() {
        return registrationOpen;
    }

    public static void setRegistrationOpen(boolean open) {
        registrationOpen = open;
    }

    public void registerCourse(Student student, Course course, Faculty faculty) {

        Enrollment enrollment = new Enrollment(student, course, faculty, "Enrolled");

        enrollments.add(enrollment);

        System.out.println("\nCourse Registered Successfully.");

    }

    public void dropCourse(Student student, String courseCode) {

        for (int i = 0; i < enrollments.size(); i++) {

            Enrollment enrollment = enrollments.get(i);

            if (enrollment.getStudent().getStudentId().equals(student.getStudentId())
                    && enrollment.getCourse().getCourseCode().equalsIgnoreCase(courseCode)) {

                enrollments.remove(i);

                System.out.println("\nCourse Dropped Successfully.");
                return;

            }

        }

        System.out.println("\nEnrollment Not Found.");

    }

    public void viewEnrolledCourses(Student student) {

        System.out.println("\n==============================================");
        System.out.println("          ENROLLED COURSES");
        System.out.println("==============================================");

        boolean found = false;

        for (Enrollment enrollment : enrollments) {

            if (enrollment.getStudent().getStudentId().equals(student.getStudentId())) {

                System.out.println(enrollment);
                found = true;

            }

        }

        if (!found) {

            System.out.println("No Courses Enrolled.");

        }

    }

    public void displayEnrollments() {

        System.out.println("\n==============================================");
        System.out.println("           ALL ENROLLMENTS");
        System.out.println("==============================================");

        if (enrollments.isEmpty()) {

            System.out.println("No Enrollment Records.");
            return;

        }

        for (Enrollment enrollment : enrollments) {

            System.out.println(enrollment);

        }

    }

    public ArrayList<Enrollment> getEnrollments() {

        return enrollments;

    }

}
