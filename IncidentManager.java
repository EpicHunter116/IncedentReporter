import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class IncidentManager {
    private IncidentDAO dao;
    private Scanner input;

    public IncidentManager(IncidentDAO dao, Scanner input) {
        this.dao = dao;
        this.input = input;
    }

    public void createIncident() {
        System.out.print("Enter Incident ID: ");
        int id = Integer.parseInt(input.nextLine());
        System.out.print("Enter User Name: ");
        String user = input.nextLine();
        System.out.print("Enter Issue Description: ");
        String issue = input.nextLine();

        Incident incident = new Incident(id, user, issue);
        dao.addIncident(incident);
        System.out.println("Incident logged successfully.");
    }

    public void viewAllIncidents() {
        List<Incident> all = dao.getAllIncidents();
        if (all.isEmpty()) {
            System.out.println("No incidents found.");
        } else {
            all.forEach(System.out::println);
        }
    }

    public void updateIncident() {
        System.out.print("Enter Incident ID to update: ");
        int id = Integer.parseInt(input.nextLine());
        for (Incident inc : dao.getAllIncidents()) {
            if (inc.getIncidentId() == id) {
                System.out.print("Enter Resolution Steps: ");
                inc.setResolutionSteps(input.nextLine());
                System.out.print("Enter Technician Notes: ");
                inc.setTechnicianNotes(input.nextLine());
                System.out.print("Enter Status (Open/Resolved): ");
                String status = input.nextLine();
                inc.setStatus(status);
                if (status.equalsIgnoreCase("Resolved")) {
                    inc.setResolvedAt(LocalDateTime.now());
                }
                dao.updateIncident(inc);
                System.out.println("Incident updated.");
                return;
            }
        }
        System.out.println("Incident not found.");
    }

    public void deleteIncident() {
        System.out.print("Enter Incident ID to delete: ");
        int id = Integer.parseInt(input.nextLine());
        dao.deleteIncident(id);
        System.out.println("Incident deleted if it existed.");
    }

    public void viewUnresolvedCount() {
        long count = dao.getAllIncidents().stream()
                .filter(inc -> inc.getStatus().equalsIgnoreCase("Open"))
                .count();
        System.out.println("Unresolved incidents: " + count);
    }

    public void viewResolutionTimeline() {
        for (Incident inc : dao.getAllIncidents()) {
            if (inc.getResolvedAt() != null) {
                Duration duration = Duration.between(inc.getCreatedAt(), inc.getResolvedAt());
                System.out.printf("Incident #%d resolved in %d minutes.%n",
                        inc.getIncidentId(), duration.toMinutes());
            }
        }
    }
}