import java.time.LocalDateTime;

public class Incident {
    private int incidentId;
    private String userName;
    private String issueDescription;
    private String resolutionSteps;
    private String technicianNotes;
    private String status; // "Open", "Resolved"
    private LocalDateTime createdAt;
    private LocalDateTime resolvedAt;

    public Incident(int incidentId, String userName, String issueDescription) {
        this.incidentId = incidentId;
        this.userName = userName;
        this.issueDescription = issueDescription;
        this.status = "Open";
        this.createdAt = LocalDateTime.now();
    }

    // Getters and setters
    public int getIncidentId() { return incidentId; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getIssueDescription() { return issueDescription; }
    public void setIssueDescription(String issueDescription) { this.issueDescription = issueDescription; }
    public String getResolutionSteps() { return resolutionSteps; }
    public void setResolutionSteps(String resolutionSteps) { this.resolutionSteps = resolutionSteps; }
    public String getTechnicianNotes() { return technicianNotes; }
    public void setTechnicianNotes(String technicianNotes) { this.technicianNotes = technicianNotes; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getResolvedAt() { return resolvedAt; }
    public void setResolvedAt(LocalDateTime resolvedAt) { this.resolvedAt = resolvedAt; }

    @Override
    public String toString() {
        return String.format(
            "Incident #%d | User: %s | Status: %s | Created: %s | Resolved: %s\nIssue: %s\nResolution: %s\nNotes: %s\n",
            incidentId, userName, status, createdAt,
            (resolvedAt != null ? resolvedAt : "N/A"),
            issueDescription,
            (resolutionSteps != null ? resolutionSteps : "N/A"),
            (technicianNotes != null ? technicianNotes : "N/A")
        );
    }
}