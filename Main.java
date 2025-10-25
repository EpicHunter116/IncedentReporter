import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        IncidentDAO dao = new IncidentDAO();
        IncidentManager manager = new IncidentManager(dao, input);

        boolean running = true;
        while (running) {
            System.out.println("\n--- IT Support Incident Tracker ---");
            System.out.println("1. Log New Incident");
            System.out.println("2. View All Incidents");
            System.out.println("3. Update Incident");
            System.out.println("4. Delete Incident");
            System.out.println("5. View Unresolved Count");
            System.out.println("6. View Resolution Timeline");
            System.out.println("7. Quit");
            System.out.print("Choice: ");

            String choice = input.nextLine();
            switch (choice) {
                case "1" -> manager.createIncident();
                case "2" -> manager.viewAllIncidents();
                case "3" -> manager.updateIncident();
                case "4" -> manager.deleteIncident();
                case "5" -> manager.viewUnresolvedCount();
                case "6" -> manager.viewResolutionTimeline();
                case "7" -> running = false;
                default -> System.out.println("Invalid choice.");
            }
        }
        input.close();
    }
}