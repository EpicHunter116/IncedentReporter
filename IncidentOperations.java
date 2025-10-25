import java.util.List;

public interface IncidentOperations {
    void addIncident(Incident incident);
    List<Incident> getAllIncidents();
    void updateIncident(Incident incident);
    void deleteIncident(int id);
}