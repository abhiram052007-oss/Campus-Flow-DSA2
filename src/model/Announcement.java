package model;

public class Announcement {

    private String announcementId;
    private Faculty faculty;
    private String title;
    private String message;
    private String date;

    public Announcement() {

    }

    public Announcement(String announcementId, Faculty faculty,
            String title, String message, String date) {

        this.announcementId = announcementId;
        this.faculty = faculty;
        this.title = title;
        this.message = message;
        this.date = date;
    }

    public String getAnnouncementId() {
        return announcementId;
    }

    public void setAnnouncementId(String announcementId) {
        this.announcementId = announcementId;
    }

    public Faculty getFaculty() {
        return faculty;
    }

    public void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "Announcement ID : " + announcementId +
               "\nFaculty : " + faculty.getName() +
               "\nTitle : " + title +
               "\nMessage : " + message +
               "\nDate : " + date;
    }
}