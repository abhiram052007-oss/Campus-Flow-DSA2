package datastructures;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.PriorityQueue;

public class CampusGraph {

    private HashMap<String, ArrayList<Edge>> graph;

    public CampusGraph() {

        graph = new HashMap<>();

        initializeCampus();

    }

    class Edge {

        String destination;
        int distance;

        Edge(String destination, int distance) {

            this.destination = destination;
            this.distance = distance;

        }

    }

    public void addBuilding(String building) {

        graph.putIfAbsent(building, new ArrayList<>());

    }

    public void addRoad(String source, String destination, int distance) {

        addBuilding(source);
        addBuilding(destination);
        graph.get(source).add(new Edge(destination, distance));
        graph.get(destination).add(new Edge(source, distance));

    }

    private void initializeCampus() {

        addBuilding("Main Gate");
        addBuilding("Admin Block");
        addBuilding("Library");
        addBuilding("CSE Block");
        addBuilding("ECE Block");
        addBuilding("Mechanical Block");
        addBuilding("Civil Block");
        addBuilding("AI Lab");
        addBuilding("Programming Lab");
        addBuilding("Seminar Hall");
        addBuilding("Auditorium");
        addBuilding("Food Court");
        addBuilding("Parking");
        addBuilding("Sports Complex");
        addBuilding("Medical Centre");
        addBuilding("Boys Hostel");
        addBuilding("Girls Hostel");

        addRoad("Main Gate", "Admin Block", 100);

        addRoad("Admin Block", "Library", 120);

        addRoad("Library", "CSE Block", 90);
        addRoad("Library", "ECE Block", 110);

        addRoad("CSE Block", "Programming Lab", 30);
        addRoad("CSE Block", "AI Lab", 40);

        addRoad("ECE Block", "Seminar Hall", 60);

        addRoad("Seminar Hall", "Auditorium", 35);

        addRoad("Auditorium", "Food Court", 70);

        addRoad("Food Court", "Parking", 45);

        addRoad("Parking", "Medical Centre", 55);

        addRoad("Parking", "Sports Complex", 100);

        addRoad("Sports Complex", "Boys Hostel", 60);

        addRoad("Sports Complex", "Girls Hostel", 65);

    }

    public HashMap<String, ArrayList<Edge>> getGraph() {

        return graph;

    }

    public void displayCampus() {

        System.out.println("\n========== KL UNIVERSITY CAMPUS MAP ==========\n");

        for (String building : graph.keySet()) {

            System.out.print(building + " -> ");

            for (Edge edge : graph.get(building)) {

                System.out.print(edge.destination + "(" + edge.distance + "m) ");

            }

            System.out.println();

        }

    }

    public boolean containsBuilding(String building) {

        return graph.containsKey(building);

    }

    public ArrayList<String> getBuildings() {

        ArrayList<String> buildings = new ArrayList<>(graph.keySet());
        Collections.sort(buildings);
        return buildings;

    }

    public ArrayList<String> shortestPath(String source, String destination) {

        HashMap<String, Integer> distance = new HashMap<>();
        HashMap<String, String> parent = new HashMap<>();
        HashSet<String> visited = new HashSet<>();

        for (String building : graph.keySet()) {
            distance.put(building, Integer.MAX_VALUE);
        }

        if (!graph.containsKey(source) || !graph.containsKey(destination)) {
            return new ArrayList<>();
        }

        PriorityQueue<String> queue = new PriorityQueue<>(
                (a, b) -> Integer.compare(distance.get(a), distance.get(b)));

        distance.put(source, 0);
        queue.add(source);

        while (!queue.isEmpty()) {

            String current = queue.poll();

            if (!visited.add(current)) {
                continue;
            }

            if (current.equals(destination)) {
                break;
            }

            for (Edge edge : graph.get(current)) {

                int newDistance = distance.get(current) + edge.distance;

                if (newDistance < distance.get(edge.destination)) {
                    distance.put(edge.destination, newDistance);
                    parent.put(edge.destination, current);
                    queue.add(edge.destination);
                }

            }

        }

        if (distance.get(destination) == Integer.MAX_VALUE) {
            return new ArrayList<>();
        }

        ArrayList<String> path = new ArrayList<>();
        String current = destination;

        while (current != null) {
            path.add(current);
            current = parent.get(current);
        }

        Collections.reverse(path);
        path.add("Distance: " + distance.get(destination) + "m");
        return path;

    }

}
