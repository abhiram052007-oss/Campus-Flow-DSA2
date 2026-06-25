package model;

public class Student implements Comparable<Student> {

    private String studentId;
    private String name;
    private String department;
    private int year;
    private String section;

    public Student() {

    }

    public Student(String studentId, String name, String department, int year, String section) {

        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.year = year;
        this.section = section;

    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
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

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    @Override
    public int compareTo(Student s) {

        return this.studentId.compareTo(s.studentId);

    }

    @Override
    public String toString() {

        return String.format("%-12s %-20s %-10s %-6d %-8s",
                studentId,
                name,
                department,
                year,
                section);

    }

}