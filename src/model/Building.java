package model;

import java.util.ArrayList;

public class Building implements Comparable<Building> {

    private String buildingName;
    private ArrayList<Resource> resources;

    public Building() {

        resources = new ArrayList<>();

    }

    public Building(String buildingName) {

        this.buildingName = buildingName;
        resources = new ArrayList<>();

    }

    public String getBuildingName() {
        return buildingName;
    }

    public void setBuildingName(String buildingName) {
        this.buildingName = buildingName;
    }

    public ArrayList<Resource> getResources() {
        return resources;
    }

    public void addResource(Resource resource) {

        resources.add(resource);

    }

    @Override
    public int compareTo(Building building) {

        return this.buildingName.compareToIgnoreCase(building.buildingName);

    }

    @Override
    public String toString() {

        return String.format("%-25s %-10d",
                buildingName,
                resources.size());

    }

}