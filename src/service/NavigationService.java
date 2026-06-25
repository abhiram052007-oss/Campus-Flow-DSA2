package service;

import java.util.ArrayList;
import java.util.Scanner;

import datastructures.CampusGraph;
import main.Main;

public class NavigationService {

    private CampusGraph campusGraph;
    private Scanner sc;

    public NavigationService() {

        campusGraph = new CampusGraph();
        sc = Main.sc;

    }

    public void searchCampusFacilities() {

        System.out.println("\n================================");
        System.out.println("    SEARCH CAMPUS FACILITIES");
        System.out.println("================================");

        for (String building : campusGraph.getBuildings()) {
            System.out.println(building);
        }

    }

    public void navigateToBuilding() {

        System.out.println("\n================================");
        System.out.println("      BUILDING NAVIGATION");
        System.out.println("================================");
        System.out.print("Source      : ");
        String source = sc.nextLine();

        System.out.print("Destination : ");
        String destination = sc.nextLine();

        printShortestPath(source, destination);

    }

    public void navigateToResource() {

        System.out.println("\n================================");
        System.out.println("      RESOURCE NAVIGATION");
        System.out.println("================================");
        System.out.print("Source Building      : ");
        String source = sc.nextLine();

        System.out.print("Destination Building : ");
        String destination = sc.nextLine();

        printShortestPath(source, destination);

    }

    public void displayCampusMap() {

        System.out.println("\n================================");
        System.out.println("         CAMPUS MAP");
        System.out.println("================================");
        campusGraph.displayCampus();

    }

    public void shortestPath() {

        System.out.println("\n================================");
        System.out.println("       SHORTEST PATH");
        System.out.println("================================");
        System.out.print("Source      : ");
        String source = sc.nextLine();

        System.out.print("Destination : ");
        String destination = sc.nextLine();

        printShortestPath(source, destination);

    }

    public void buildingConnectivity() {

        System.out.println("\n================================");
        System.out.println("    BUILDING CONNECTIVITY");
        System.out.println("================================");
        campusGraph.displayCampus();
        System.out.println("Campus connectivity is represented using an adjacency list graph.");

    }

    private void printShortestPath(String source, String destination) {

        ArrayList<String> path = campusGraph.shortestPath(source, destination);

        if (path.isEmpty()) {
            System.out.println("No path found. Please check building names.");
            return;
        }

        System.out.println("Shortest Path using Dijkstra Algorithm:");

        for (int i = 0; i < path.size(); i++) {
            if (i == path.size() - 1) {
                System.out.println(path.get(i));
            } else {
                System.out.print(path.get(i));
                if (i < path.size() - 2) {
                    System.out.print(" -> ");
                }
            }
        }

    }

}
