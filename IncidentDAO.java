import java.util.ArrayList;
import java.util.List;

public class IncidentDAO implements IncidentOperations {
    private List<Incident> incidents = new ArrayList<>();

    @Override
    public void addIncident(Incident incident) {
        incidents.add(incident);
    }

    @Override
    public List<Incident> getAllIncidents() {
        return new ArrayList<>(incidents);
    }

    @Override
    public void updateIncident(Incident incident) {
        for (int i = 0; i < incidents.size(); i++) {
            if (incidents.get(i).getIncidentId() == incident.getIncidentId()) {
                incidents.set(i, incident);
                return;
            }
        }
    }

    @Override
    public void deleteIncident(int id) {
        incidents.removeIf(inc -> inc.getIncidentId() == id);
    }
}