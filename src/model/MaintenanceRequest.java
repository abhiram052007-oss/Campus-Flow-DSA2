package model;

public class MaintenanceRequest {

    private String studentId;
    private String buildingName;
    private String resourceId;
    private String issueDescription;
    private String status;

    public MaintenanceRequest() {

    }

    public MaintenanceRequest(String studentId,
                              String buildingName,
                              String resourceId,
                              String issueDescription,
                              String status) {

        this.studentId = studentId;
        this.buildingName = buildingName;
        this.resourceId = resourceId;
        this.issueDescription = issueDescription;
        this.status = status;

    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getBuildingName() {
        return buildingName;
    }

    public void setBuildingName(String buildingName) {
        this.buildingName = buildingName;
    }

    public String getResourceId() {
        return resourceId;
    }

    public void setResourceId(String resourceId) {
        this.resourceId = resourceId;
    }

    public String getIssueDescription() {
        return issueDescription;
    }

    public void setIssueDescription(String issueDescription) {
        this.issueDescription = issueDescription;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {

        return String.format("%-12s %-20s %-12s %-30s %-10s",
                studentId,
                buildingName,
                resourceId,
                issueDescription,
                status);

    }

}