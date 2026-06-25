package service;

import java.util.ArrayList;

import model.TeachingAssignment;
import model.Timetable;

public class TimetableService {

    private Timetable timetable;

    public TimetableService() {

        timetable = new Timetable("TT-2026");

    }

    public void generateTimetable(ArrayList<TeachingAssignment> assignments) {

        timetable.getAssignments().clear();

        for (TeachingAssignment assignment : assignments) {

            timetable.addAssignment(assignment);

        }

        System.out.println("\n================================");
        System.out.println("    TIMETABLE GENERATED");
        System.out.println("================================");
        System.out.println("Timetable Generated Successfully.");

    }

    public void addTeachingAssignment(TeachingAssignment assignment) {

        timetable.addAssignment(assignment);

        System.out.println("Teaching Assignment Added.");

    }

    public void removeTeachingAssignment(TeachingAssignment assignment) {

        timetable.removeAssignment(assignment);

        System.out.println("Teaching Assignment Removed.");

    }

    public void viewTimetable() {

        timetable.displayTimetable();

    }

    public Timetable getTimetable() {

        return timetable;

    }

}