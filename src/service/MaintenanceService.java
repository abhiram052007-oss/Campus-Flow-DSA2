package service;

import java.util.ArrayList;
import java.util.Scanner;

import main.Main;
import model.MaintenanceRequest;

public class MaintenanceService {

    private static ArrayList<MaintenanceRequest> requests = new ArrayList<>();
    private Scanner sc;

    public MaintenanceService() {

        sc = Main.sc;

    }

    public void raiseRequest() {

        System.out.println("\n================================");
        System.out.println("     RAISE MAINTENANCE REQUEST");
        System.out.println("================================");

        System.out.print("Student ID : ");
        String studentId = sc.nextLine();

        System.out.print("Building Name : ");
        String building = sc.nextLine();

        System.out.print("Resource ID : ");
        String resource = sc.nextLine();

        System.out.print("Issue Description : ");
        String issue = sc.nextLine();

        requests.add(new MaintenanceRequest(studentId, building, resource, issue, "Pending"));

        System.out.println("\nRequest Submitted Successfully.");

    }

    public void viewRequests() {

        System.out.println("\n================================");
        System.out.println("      MAINTENANCE REQUESTS");
        System.out.println("================================");

        if(requests.isEmpty()) {

            System.out.println("No Requests Available.");
            return;

        }

        for(int i=0;i<requests.size();i++) {

            System.out.println((i+1)+". "+requests.get(i));

        }

    }

    public void updateRequestStatus() {

        viewRequests();

        if(requests.isEmpty())
            return;

        System.out.print("\nEnter Request Number : ");
        int index = Integer.parseInt(sc.nextLine());

        if(index<1 || index>requests.size()) {

            System.out.println("Invalid Request.");
            return;

        }

        System.out.print("New Status : ");
        String status = sc.nextLine();

        requests.get(index-1).setStatus(status);

        System.out.println("Status Updated Successfully.");

    }

    public ArrayList<MaintenanceRequest> getRequests() {

        return requests;

    }

}
