package model;

import java.util.ArrayList;

public class Timetable {

    private String timetableId;
    private ArrayList<TeachingAssignment> assignments;

    public Timetable() {

        assignments = new ArrayList<>();

    }

    public Timetable(String timetableId) {

        this.timetableId = timetableId;
        assignments = new ArrayList<>();

    }

    public String getTimetableId() {
        return timetableId;
    }

    public void setTimetableId(String timetableId) {
        this.timetableId = timetableId;
    }

    public ArrayList<TeachingAssignment> getAssignments() {
        return assignments;
    }

    public void addAssignment(TeachingAssignment assignment) {

        assignments.add(assignment);

    }

    public void removeAssignment(TeachingAssignment assignment) {

        assignments.remove(assignment);

    }

    public void displayTimetable() {

        System.out.println("\n========================================");
        System.out.println("            TIMETABLE");
        System.out.println("========================================");

        if(assignments.isEmpty()) {

            System.out.println("No Timetable Available.");
            return;

        }

        System.out.printf("%-20s %-25s %-15s %-20s\n",
                "FACULTY",
                "COURSE",
                "RESOURCE",
                "TIME SLOT");

        System.out.println("--------------------------------------------------------------------------");

        for(TeachingAssignment assignment : assignments) {

            System.out.println(assignment);

        }

    }

}