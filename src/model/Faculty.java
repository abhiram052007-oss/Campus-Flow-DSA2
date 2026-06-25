package model;

public class Faculty implements Comparable<Faculty> {

    private String facultyId;
    private String name;
    private String department;
    private String designation;
    private String specialization;

    public Faculty() {

    }

    public Faculty(String facultyId, String name, String department,
                   String designation, String specialization) {

        this.facultyId = facultyId;
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.specialization = specialization;

    }

    public String getFacultyId() {
        return facultyId;
    }

    public void setFacultyId(String facultyId) {
        this.facultyId = facultyId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public int compareTo(Faculty faculty) {

        return this.facultyId.compareTo(faculty.facultyId);

    }

    @Override
    public String toString() {

        return String.format("%-12s %-20s %-12s %-15s %-20s",
                facultyId,
                name,
                department,
                designation,
                specialization);

    }

}