package model;

public class TeachingAssignment {

    private Faculty faculty;
    private Course course;
    private Resource resource;
    private TimeSlot timeSlot;

    public TeachingAssignment() {

    }

    public TeachingAssignment(Faculty faculty, Course course,
                              Resource resource, TimeSlot timeSlot) {

        this.faculty = faculty;
        this.course = course;
        this.resource = resource;
        this.timeSlot = timeSlot;

    }

    public Faculty getFaculty() {
        return faculty;
    }

    public void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Resource getResource() {
        return resource;
    }

    public void setResource(Resource resource) {
        this.resource = resource;
    }

    public TimeSlot getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(TimeSlot timeSlot) {
        this.timeSlot = timeSlot;
    }

    @Override
    public String toString() {

        return String.format("%-20s %-25s %-15s %-20s",
                faculty.getName(),
                course.getCourseName(),
                resource.getResourceId(),
                timeSlot);

    }

}