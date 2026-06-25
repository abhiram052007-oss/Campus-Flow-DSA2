package service;

import java.util.ArrayList;
import java.util.Scanner;

import datastructures.AVLTree;
import datastructures.CampusGraph;
import datastructures.FenwickTree;
import datastructures.SegmentTree;
import main.Main;
import model.Building;
import model.Course;
import model.Faculty;
import model.Resource;
import model.TeachingAssignment;
import model.TimeSlot;

public class AdminService {

    private StudentService studentService;
    private FacultyService facultyService;
    private AcademicService academicService;
    private CourseRegistrationService courseRegistrationService;
    private MaintenanceService maintenanceService;
    private ReportService reportService;
    private TimetableService timetableService;

    private static ArrayList<Building> buildings = new ArrayList<>();
    private static ArrayList<Resource> resources = new ArrayList<>();

    static {
        CampusGraph cg = new CampusGraph();
        for (String buildingName : cg.getBuildings()) {
            buildings.add(new Building(buildingName));
        }

        // Pre-populate default resources
        addDefaultResource("CSE-LH1", "Classroom", "CSE Block", 80);
        addDefaultResource("CSE-LH2", "Classroom", "CSE Block", 80);
        addDefaultResource("ECE-LH1", "Classroom", "ECE Block", 70);
        addDefaultResource("AI-LAB", "Laboratory", "AI Lab", 40);
        addDefaultResource("PROG-LAB", "Laboratory", "Programming Lab", 60);
        addDefaultResource("SEM-HALL", "Seminar Hall", "Seminar Hall", 120);
        addDefaultResource("AUDI-1", "Auditorium", "Auditorium", 500);
        addDefaultResource("LIB-ROOM", "Reading Room", "Library", 150);
        addDefaultResource("ADM-CONF", "Conference Room", "Admin Block", 50);
    }

    private static void addDefaultResource(String id, String type, String buildingName, int capacity) {
        Resource r = new Resource(id, type, buildingName, capacity, true);
        resources.add(r);
        for (Building b : buildings) {
            if (b.getBuildingName().equalsIgnoreCase(buildingName)) {
                b.addResource(r);
                break;
            }
        }
    }

    private Scanner sc;

    public AdminService() {

        studentService = new StudentService();
        facultyService = new FacultyService();
        academicService = new AcademicService();
        courseRegistrationService = new CourseRegistrationService();
        maintenanceService = new MaintenanceService();
        reportService = new ReportService();
        timetableService = new TimetableService();

        sc = Main.sc;

    }

    // ================= USER MANAGEMENT =================

    public void manageStudents() {

        studentService.manageStudents();

    }

    public void manageFaculty() {

        facultyService.manageFaculty();

    }

    // ================= BUILDING MANAGEMENT =================

    public void manageBuildings() {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("      BUILDING MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. Add Building");
            System.out.println("2. Search Building");
            System.out.println("3. Update Building");
            System.out.println("4. Delete Building");
            System.out.println("5. Display Buildings");
            System.out.println("6. Back");

            System.out.print("\nChoice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch(choice) {

            case 1:
                addBuilding();
                break;

            case 2:
                searchBuilding();
                break;

            case 3:
                updateBuilding();
                break;

            case 4:
                deleteBuilding();
                break;

            case 5:
                displayBuildings();
                break;

            }

        } while(choice != 6);

    }

    private void addBuilding() {

        System.out.print("\nBuilding Name : ");

        String name = sc.nextLine();

        if(findBuilding(name) != null) {

            System.out.println("Building Already Exists.");
            return;

        }

        buildings.add(new Building(name));

        System.out.println("Building Added Successfully.");

    }

    private void searchBuilding() {

        System.out.print("\nEnter Building Name : ");

        String name = sc.nextLine();

        Building building = findBuilding(name);

        if(building == null)

            System.out.println("Building Not Found.");

        else

            System.out.println(building);

    }

    private void updateBuilding() {

        System.out.print("\nEnter Building Name : ");

        String name = sc.nextLine();

        Building building = findBuilding(name);

        if(building == null) {

            System.out.println("Building Not Found.");
            return;

        }

        System.out.print("New Building Name : ");

        building.setBuildingName(sc.nextLine());

        System.out.println("Updated Successfully.");

    }

    private void deleteBuilding() {

        System.out.print("\nEnter Building Name : ");

        String name = sc.nextLine();

        Building building = findBuilding(name);

        if(building == null) {

            System.out.println("Building Not Found.");
            return;

        }

        buildings.remove(building);

        System.out.println("Deleted Successfully.");

    }

    private void displayBuildings() {

        if(buildings.isEmpty()) {

            System.out.println("\nNo Buildings Available.");
            return;

        }

        System.out.println("\n========== BUILDINGS ==========");

        for(Building building : buildings)

            System.out.println(building);

    }

    private Building findBuilding(String name) {

        for(Building building : buildings)

            if(building.getBuildingName().equalsIgnoreCase(name))

                return building;

        return null;

    }

    // ================= RESOURCE MANAGEMENT =================

    public void manageResources() {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("       RESOURCE MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. Add Resource");
            System.out.println("2. Search Resource");
            System.out.println("3. Update Resource");
            System.out.println("4. Delete Resource");
            System.out.println("5. Display Resources");
            System.out.println("6. Back");
            System.out.print("\nChoice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch(choice) {
            case 1:
                addResource();
                break;
            case 2:
                searchResource();
                break;
            case 3:
                updateResource();
                break;
            case 4:
                deleteResource();
                break;
            case 5:
                displayResources();
                break;
            case 6:
                break;
            default:
                System.out.println("Invalid Choice.");
            }

        } while(choice != 6);

    }

    private void addResource() {

        System.out.print("\nResource ID : ");
        String id = sc.nextLine();

        if(findResource(id) != null) {
            System.out.println("Resource Already Exists.");
            return;
        }

        System.out.print("Resource Type : ");
        String type = sc.nextLine();

        System.out.print("Building Name : ");
        String buildingName = sc.nextLine();

        Building building = findBuilding(buildingName);

        if(building == null) {
            building = new Building(buildingName);
            buildings.add(building);
        }

        System.out.print("Capacity : ");
        int capacity = Integer.parseInt(sc.nextLine());

        Resource resource = new Resource(id, type, buildingName, capacity, true);

        resources.add(resource);
        building.addResource(resource);

        System.out.println("Resource Added Successfully.");

    }

    private void searchResource() {

        System.out.print("\nEnter Resource ID : ");
        Resource resource = findResource(sc.nextLine());

        if(resource == null)
            System.out.println("Resource Not Found.");
        else
            System.out.println(resource);

    }

    private void updateResource() {

        System.out.print("\nEnter Resource ID : ");
        Resource resource = findResource(sc.nextLine());

        if(resource == null) {
            System.out.println("Resource Not Found.");
            return;
        }

        System.out.print("New Resource Type : ");
        resource.setResourceType(sc.nextLine());

        System.out.print("New Building Name : ");
        resource.setBuildingName(sc.nextLine());

        System.out.print("New Capacity : ");
        resource.setCapacity(Integer.parseInt(sc.nextLine()));

        System.out.print("Available (true/false) : ");
        resource.setAvailable(Boolean.parseBoolean(sc.nextLine()));

        System.out.println("Resource Updated Successfully.");

    }

    private void deleteResource() {

        System.out.print("\nEnter Resource ID : ");
        Resource resource = findResource(sc.nextLine());

        if(resource == null) {
            System.out.println("Resource Not Found.");
            return;
        }

        resources.remove(resource);

        Building building = findBuilding(resource.getBuildingName());
        if(building != null) {
            building.getResources().remove(resource);
        }

        System.out.println("Resource Deleted Successfully.");

    }

    private void displayResources() {

        if(resources.isEmpty()) {
            System.out.println("\nNo Resources Available.");
            return;
        }

        AVLTree<Resource> resourceIndex = new AVLTree<>();
        for(Resource resource : resources) {
            resourceIndex.insert(resource);
        }

        System.out.printf("%-10s %-18s %-20s %-10s %-10s\n",
                "ID","TYPE","BUILDING","CAPACITY","STATUS");
        System.out.println("------------------------------------------------------------------------");
        resourceIndex.inorder();

    }

    private Resource findResource(String id) {

        for(Resource resource : resources)
            if(resource.getResourceId().equalsIgnoreCase(id))
                return resource;

        return null;

    }

    // ================= ACADEMIC =================

    public void manageCourses() {

        academicService.manageCourses();

    }

    public void assignFacultyToCourse() {

        System.out.println("\n========== FACULTY ASSIGNMENT ==========");

        System.out.print("Faculty ID : ");
        Faculty faculty = facultyService.findFaculty(sc.nextLine());

        if(faculty == null) {
            System.out.println("Faculty Not Found.");
            return;
        }

        System.out.print("Course Code : ");
        Course course = academicService.findCourse(sc.nextLine());

        if(course == null) {
            System.out.println("Course Not Found.");
            return;
        }

        System.out.print("Resource ID : ");
        Resource resource = findResource(sc.nextLine());

        if(resource == null) {
            System.out.println("Resource Not Found.");
            return;
        }

        System.out.print("Day : ");
        String day = sc.nextLine();

        System.out.print("Start Time : ");
        String start = sc.nextLine();

        System.out.print("End Time : ");
        String end = sc.nextLine();

        TeachingAssignment assignment =
                new TeachingAssignment(faculty, course, resource, new TimeSlot(day, start, end));

        academicService.assignFacultyToCourse(faculty, course, assignment);

    }

    public void openCourseRegistration() {

        boolean currentState = CourseRegistrationService.isRegistrationOpen();
        CourseRegistrationService.setRegistrationOpen(!currentState);
        System.out.println("\nCourse Registration is now " + (!currentState ? "Open." : "Closed."));

    }

    public void viewStudentEnrollments() {

        courseRegistrationService.displayEnrollments();

    }

    public void generateTimetable() {

        timetableService.generateTimetable(academicService.getAssignments());
        timetableService.viewTimetable();

    }

    public void assignResources() {

        displayResources();

    }

    public void reallocateResources() {

        System.out.println("\n========== REALLOCATE RESOURCE ==========");
        System.out.print("Resource ID : ");

        Resource resource = findResource(sc.nextLine());

        if(resource == null) {
            System.out.println("Resource Not Found.");
            return;
        }

        resource.setAvailable(!resource.isAvailable());
        System.out.println("Resource status changed to "
                + (resource.isAvailable() ? "Available." : "Occupied."));

    }

    // ================= SERVICES =================

    public void viewMaintenanceRequests() {

        maintenanceService.viewRequests();

    }

    public void updateMaintenanceStatus() {

        maintenanceService.updateRequestStatus();

    }

    // ================= REPORTS =================

    public void viewClassroomUtilization() {

        if(resources.isEmpty()) {
            reportService.viewClassroomUtilization();
            return;
        }

        int[] usage = new int[resources.size()];

        for(int i = 0; i < resources.size(); i++) {
            usage[i] = resources.get(i).isAvailable() ? 0 : resources.get(i).getCapacity();
        }

        SegmentTree segmentTree = new SegmentTree(usage);

        System.out.println("\n========== CLASSROOM UTILIZATION ==========");
        System.out.println("Occupied Capacity : " + segmentTree.rangeQuery(0, usage.length - 1));
        System.out.println("Computed using Segment Tree range query.");

    }

    public void viewFacultyWorkload() {

        if(facultyService.getFaculties().isEmpty()) {
            reportService.viewFacultyWorkload();
            return;
        }

        FenwickTree workloadTree = new FenwickTree(facultyService.getFaculties().size());

        for(int i = 0; i < facultyService.getFaculties().size(); i++) {
            Faculty faculty = facultyService.getFaculties().get(i);
            int count = 0;

            for(TeachingAssignment assignment : academicService.getAssignments()) {
                if(assignment.getFaculty().getFacultyId().equals(faculty.getFacultyId())) {
                    count++;
                }
            }

            workloadTree.update(i, count);
            System.out.println(faculty.getName() + " : " + count + " assignment(s)");
        }

        System.out.println("Total Assignments : "
                + workloadTree.rangeSum(0, facultyService.getFaculties().size() - 1));
        System.out.println("Computed using Fenwick Tree prefix sums.");

    }

    public void viewCampusResourceUsage() {

        if(resources.isEmpty()) {
            reportService.viewCampusResourceUsage();
            return;
        }

        int available = 0;
        int occupied = 0;

        for(Resource resource : resources) {
            if(resource.isAvailable())
                available++;
            else
                occupied++;
        }

        System.out.println("\n========== CAMPUS RESOURCE USAGE ==========");
        System.out.println("Available Resources : " + available);
        System.out.println("Occupied Resources  : " + occupied);
        System.out.println("Indexed/displayed with AVL Tree in Resource Management.");

    }

    public void generateReports() {

        reportService.generateReports(sc, studentService.getStudents(), facultyService.getFaculties(),
                academicService.getCourses(), resources, academicService.getAssignments(), timetableService);

    }

}
