package model;

public class Course implements Comparable<Course> {

    private String courseCode;
    private String courseName;
    private int credits;
    private String department;
    private int semester;

    public Course() {

    }

    public Course(String courseCode, String courseName, int credits,
                  String department, int semester) {

        this.courseCode = courseCode;
        this.courseName = courseName;
        this.credits = credits;
        this.department = department;
        this.semester = semester;

    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    @Override
    public int compareTo(Course course) {

        return this.courseCode.compareToIgnoreCase(course.courseCode);

    }

    @Override
    public String toString() {

        return String.format("%-10s %-30s %-8d %-15s %-10d",
                courseCode,
                courseName,
                credits,
                department,
                semester);

    }

}