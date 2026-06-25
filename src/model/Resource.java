package model;

public class Resource implements Comparable<Resource> {

    private String resourceId;
    private String resourceType;
    private String buildingName;
    private int capacity;
    private boolean available;

    public Resource() {

    }

    public Resource(String resourceId, String resourceType,
                    String buildingName, int capacity, boolean available) {

        this.resourceId = resourceId;
        this.resourceType = resourceType;
        this.buildingName = buildingName;
        this.capacity = capacity;
        this.available = available;

    }

    public String getResourceId() {
        return resourceId;
    }

    public void setResourceId(String resourceId) {
        this.resourceId = resourceId;
    }

    public String getResourceType() {
        return resourceType;
    }

    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }

    public String getBuildingName() {
        return buildingName;
    }

    public void setBuildingName(String buildingName) {
        this.buildingName = buildingName;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public int compareTo(Resource r) {

        return resourceId.compareToIgnoreCase(r.resourceId);

    }

    @Override
    public String toString() {

        return String.format("%-10s %-18s %-20s %-10d %-10s",
                resourceId,
                resourceType,
                buildingName,
                capacity,
                available ? "Available" : "Occupied");

    }

}