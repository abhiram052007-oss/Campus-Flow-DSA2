package service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

import main.Main;
import model.Announcement;
import model.Faculty;

public class AnnouncementService {

    private static ArrayList<Announcement> announcements = new ArrayList<>();
    private Scanner sc;

    public AnnouncementService() {

        sc = Main.sc;

    }

    public void postAnnouncement() {

        System.out.println("\n================================");
        System.out.println("      POST ANNOUNCEMENT");
        System.out.println("================================");

        System.out.print("Faculty ID : ");
        String facultyId = sc.nextLine();

        System.out.print("Faculty Name : ");
        String facultyName = sc.nextLine();

        System.out.print("Title : ");
        String title = sc.nextLine();

        System.out.print("Message : ");
        String message = sc.nextLine();

        Faculty faculty = new Faculty(facultyId, facultyName, "-", "-", "-");
        String id = "ANN" + (announcements.size() + 1);

        announcements.add(new Announcement(id, faculty, title, message, LocalDate.now().toString()));

        System.out.println("Announcement Posted Successfully.");

    }

    public void viewPostedAnnouncements() {

        System.out.println("\n================================");
        System.out.println("    POSTED ANNOUNCEMENTS");
        System.out.println("================================");
        displayAnnouncements();

    }

    public void editAnnouncement() {

        System.out.println("\n================================");
        System.out.println("      EDIT ANNOUNCEMENT");
        System.out.println("================================");

        if (announcements.isEmpty()) {
            System.out.println("No Announcements Available.");
            return;
        }

        System.out.print("Enter Announcement ID to edit: ");
        String id = sc.nextLine();

        Announcement announcement = null;
        for (Announcement a : announcements) {
            if (a.getAnnouncementId().equalsIgnoreCase(id)) {
                announcement = a;
                break;
            }
        }

        if (announcement == null) {
            System.out.println("Announcement Not Found.");
            return;
        }

        System.out.print("New Title (leave blank to keep current): ");
        String title = sc.nextLine();
        if (!title.trim().isEmpty()) {
            announcement.setTitle(title);
        }

        System.out.print("New Message (leave blank to keep current): ");
        String message = sc.nextLine();
        if (!message.trim().isEmpty()) {
            announcement.setMessage(message);
        }

        System.out.println("Announcement Updated Successfully.");

    }

    public void deleteAnnouncement() {

        System.out.println("\n================================");
        System.out.println("     DELETE ANNOUNCEMENT");
        System.out.println("================================");

        if (announcements.isEmpty()) {
            System.out.println("No Announcements Available.");
            return;
        }

        System.out.print("Enter Announcement ID to delete: ");
        String id = sc.nextLine();

        Announcement announcement = null;
        for (Announcement a : announcements) {
            if (a.getAnnouncementId().equalsIgnoreCase(id)) {
                announcement = a;
                break;
            }
        }

        if (announcement == null) {
            System.out.println("Announcement Not Found.");
            return;
        }

        announcements.remove(announcement);
        System.out.println("Announcement Deleted Successfully.");

    }

    public void viewAnnouncements() {

        System.out.println("\n================================");
        System.out.println("        ANNOUNCEMENTS");
        System.out.println("================================");
        displayAnnouncements();

    }

    private void displayAnnouncements() {

        if (announcements.isEmpty()) {
            System.out.println("No Announcements Available.");
            return;
        }

        for (Announcement announcement : announcements) {
            System.out.println("--------------------------------");
            System.out.println(announcement);
        }

    }

}
