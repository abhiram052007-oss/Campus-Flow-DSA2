package service;

import java.util.ArrayList;
import java.util.Scanner;

import model.Student;
import model.Faculty;
import model.Course;
import model.Resource;
import model.TeachingAssignment;

public class ReportService {

    private static class FacultyWorkload {
        Faculty faculty;
        int workload;

        FacultyWorkload(Faculty faculty, int workload) {
            this.faculty = faculty;
            this.workload = workload;
        }
    }

    public void viewClassroomUtilization() {

        System.out.println("\n================================");
        System.out.println("     CLASSROOM UTILIZATION");
        System.out.println("================================");
        System.out.println("A101 : 85%");
        System.out.println("A102 : 72%");
        System.out.println("Lab-1: 94%");
        System.out.println("Lab-2: 61%");

    }

    public void viewFacultyWorkload() {

        System.out.println("\n================================");
        System.out.println("       FACULTY WORKLOAD");
        System.out.println("================================");
        System.out.println("Dr. Ramesh : 18 Hours/Week");
        System.out.println("Dr. Priya  : 16 Hours/Week");
        System.out.println("Dr. Kumar  : 20 Hours/Week");

    }

    public void viewCampusResourceUsage() {

        System.out.println("\n================================");
        System.out.println("      CAMPUS RESOURCE USAGE");
        System.out.println("================================");
        System.out.println("Classrooms  : 78%");
        System.out.println("Laboratories: 91%");
        System.out.println("Seminar Hall: 63%");

    }

    // ================= INTERACTIVE REPORTS MODULE =================

    public void generateReports(Scanner sc, ArrayList<Student> students, ArrayList<Faculty> faculties,
            ArrayList<Course> courses, ArrayList<Resource> resources,
            ArrayList<TeachingAssignment> assignments, TimetableService timetableService) {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("        GENERATE REPORTS");
            System.out.println("================================");
            System.out.println("1. Student Report");
            System.out.println("2. Faculty Report");
            System.out.println("3. Course Report");
            System.out.println("4. Resource Report");
            System.out.println("5. Timetable Report");
            System.out.println("6. Back");
            System.out.print("\nChoice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

            case 1:
                generateStudentReport(sc, students);
                break;

            case 2:
                generateFacultyReport(sc, faculties, assignments);
                break;

            case 3:
                generateCourseReport(courses);
                break;

            case 4:
                generateResourceReport(sc, resources);
                break;

            case 5:
                generateTimetableReport(timetableService, assignments);
                break;

            case 6:
                break;

            default:
                System.out.println("\nInvalid Choice!");
            }

        } while (choice != 6);

    }

    private void generateStudentReport(Scanner sc, ArrayList<Student> students) {

        System.out.println("\n================================");
        System.out.println("        STUDENT REPORT");
        System.out.println("================================");

        if (students.isEmpty()) {
            System.out.println("No Students Available.");
            return;
        }

        System.out.println("1. View Default List");
        System.out.println("2. View Sorted by Student ID (Quick Sort)");
        System.out.print("\nChoice : ");
        int opt = Integer.parseInt(sc.nextLine());

        ArrayList<Student> displayList = new ArrayList<>(students);

        if (opt == 2) {
            sortStudentsById(displayList);
        }

        System.out.printf("%-12s %-20s %-10s %-6s %-8s\n",
                "ID","NAME","DEPT","YEAR","SECTION");
        System.out.println("---------------------------------------------------------------");
        for (Student s : displayList) {
            System.out.println(s);
        }

    }

    private void generateFacultyReport(Scanner sc, ArrayList<Faculty> faculties, ArrayList<TeachingAssignment> assignments) {

        System.out.println("\n================================");
        System.out.println("        FACULTY REPORT");
        System.out.println("================================");

        if (faculties.isEmpty()) {
            System.out.println("No Faculty Available.");
            return;
        }

        ArrayList<FacultyWorkload> workloads = new ArrayList<>();

        for (Faculty f : faculties) {
            int count = 0;
            for (TeachingAssignment ta : assignments) {
                if (ta.getFaculty().getFacultyId().equalsIgnoreCase(f.getFacultyId())) {
                    count++;
                }
            }
            workloads.add(new FacultyWorkload(f, count));
        }

        System.out.println("1. View Default List");
        System.out.println("2. View Sorted by Workload (Heap Sort)");
        System.out.print("\nChoice : ");
        int opt = Integer.parseInt(sc.nextLine());

        if (opt == 2) {
            sortFacultyByWorkload(workloads);
        }

        System.out.printf("%-12s %-20s %-12s %-15s %-20s %-10s\n",
                "ID","NAME","DEPARTMENT","DESIGNATION","SPECIALIZATION", "WORKLOAD");
        System.out.println("-------------------------------------------------------------------------------------------------");
        for (FacultyWorkload fw : workloads) {
            System.out.printf("%-12s %-20s %-12s %-15s %-20s %-10d\n",
                    fw.faculty.getFacultyId(),
                    fw.faculty.getName(),
                    fw.faculty.getDepartment(),
                    fw.faculty.getDesignation(),
                    fw.faculty.getSpecialization(),
                    fw.workload);
        }

    }

    private void generateCourseReport(ArrayList<Course> courses) {

        System.out.println("\n================================");
        System.out.println("        COURSE REPORT");
        System.out.println("================================");

        if (courses.isEmpty()) {
            System.out.println("No Courses Available.");
            return;
        }

        System.out.printf("%-10s %-25s %-8s %-15s %-10s\n",
                "CODE","COURSE","CREDITS","DEPARTMENT","SEM");
        System.out.println("---------------------------------------------------------------------");
        for (Course c : courses) {
            System.out.println(c);
        }

    }

    private void generateResourceReport(Scanner sc, ArrayList<Resource> resources) {

        System.out.println("\n================================");
        System.out.println("        RESOURCE REPORT");
        System.out.println("================================");

        if (resources.isEmpty()) {
            System.out.println("No Resources Available.");
            return;
        }

        System.out.println("1. View Default List");
        System.out.println("2. View Sorted by Capacity (Merge Sort)");
        System.out.print("\nChoice : ");
        int opt = Integer.parseInt(sc.nextLine());

        ArrayList<Resource> displayList = new ArrayList<>(resources);

        if (opt == 2) {
            sortResourcesByCapacity(displayList);
        }

        System.out.printf("%-10s %-18s %-20s %-10s %-10s\n",
                "ID","TYPE","BUILDING","CAPACITY","STATUS");
        System.out.println("------------------------------------------------------------------------");
        for (Resource r : displayList) {
            System.out.println(r);
        }

    }

    private void generateTimetableReport(TimetableService timetableService, ArrayList<TeachingAssignment> assignments) {

        timetableService.generateTimetable(assignments);
        timetableService.viewTimetable();

    }

    // ================= DSA SORTING ALGORITHMS =================

    public void sortResourcesByCapacity(ArrayList<Resource> list) {

        System.out.println("\nSorting resources using Merge Sort...");
        mergeSort(list, 0, list.size() - 1);
        System.out.println("Sorting completed successfully.");

    }

    private void mergeSort(ArrayList<Resource> list, int l, int r) {

        if (l < r) {
            int m = l + (r - l) / 2;

            mergeSort(list, l, m);
            mergeSort(list, m + 1, r);

            merge(list, l, m, r);
        }

    }

    private void merge(ArrayList<Resource> list, int l, int m, int r) {

        int n1 = m - l + 1;
        int n2 = r - m;

        ArrayList<Resource> L = new ArrayList<>(n1);
        ArrayList<Resource> R = new ArrayList<>(n2);

        for (int i = 0; i < n1; ++i)
            L.add(list.get(l + i));
        for (int j = 0; j < n2; ++j)
            R.add(list.get(m + 1 + j));

        int i = 0, j = 0;
        int k = l;

        while (i < n1 && j < n2) {
            if (L.get(i).getCapacity() <= R.get(j).getCapacity()) {
                list.set(k, L.get(i));
                i++;
            } else {
                list.set(k, R.get(j));
                j++;
            }
            k++;
        }

        while (i < n1) {
            list.set(k, L.get(i));
            i++;
            k++;
        }

        while (j < n2) {
            list.set(k, R.get(j));
            j++;
            k++;
        }

    }

    public void sortFacultyByWorkload(ArrayList<FacultyWorkload> list) {

        System.out.println("\nSorting faculty using Heap Sort...");
        int n = list.size();

        for (int i = n / 2 - 1; i >= 0; i--)
            heapify(list, n, i);

        for (int i = n - 1; i > 0; i--) {
            FacultyWorkload temp = list.get(0);
            list.set(0, list.get(i));
            list.set(i, temp);

            heapify(list, i, 0);
        }
        System.out.println("Sorting completed successfully.");

    }

    private void heapify(ArrayList<FacultyWorkload> list, int n, int i) {

        int largest = i;
        int l = 2 * i + 1;
        int r = 2 * i + 2;

        if (l < n && list.get(l).workload > list.get(largest).workload)
            largest = l;

        if (r < n && list.get(r).workload > list.get(largest).workload)
            largest = r;

        if (largest != i) {
            FacultyWorkload swap = list.get(i);
            list.set(i, list.get(largest));
            list.set(largest, swap);

            heapify(list, n, largest);
        }

    }

    public void sortStudentsById(ArrayList<Student> list) {

        System.out.println("\nSorting students using Quick Sort...");
        quickSort(list, 0, list.size() - 1);
        System.out.println("Sorting completed successfully.");

    }

    private void quickSort(ArrayList<Student> list, int low, int high) {

        if (low < high) {
            int pi = partition(list, low, high);
            quickSort(list, low, pi - 1);
            quickSort(list, pi + 1, high);
        }

    }

    private int partition(ArrayList<Student> list, int low, int high) {

        Student pivot = list.get(high);
        int i = (low - 1);

        for (int j = low; j < high; j++) {
            if (list.get(j).compareTo(pivot) < 0) {
                i++;
                Student temp = list.get(i);
                list.set(i, list.get(j));
                list.set(j, temp);
            }
        }

        Student temp = list.get(i + 1);
        list.set(i + 1, list.get(high));
        list.set(high, temp);

        return i + 1;

    }

}