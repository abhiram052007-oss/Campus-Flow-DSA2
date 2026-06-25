package model;

public class Enrollment {

    private Student student;
    private Course course;
    private Faculty faculty;
    private String status;

    public Enrollment() {

    }

    public Enrollment(Student student, Course course, Faculty faculty, String status) {

        this.student = student;
        this.course = course;
        this.faculty = faculty;
        this.status = status;

    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Faculty getFaculty() {
        return faculty;
    }

    public void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {

        return String.format("%-15s %-25s %-20s %-12s",
                student.getName(),
                course.getCourseName(),
                faculty.getName(),
                status);

    }

}