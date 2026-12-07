
package rescuedesk.services;

import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Comparator;

import rescuedesk.models.Incident;

public class IncidentManager {

    private ArrayList<Incident> incidents;
    private PriorityQueue<Incident> pendingIncidents;

    public IncidentManager() {

        incidents = new ArrayList<>();

        pendingIncidents = new PriorityQueue<>(
            Comparator.comparingInt(
                incident -> getPriority(incident.getSeverity())
            )
        );
    }

    // Determine incident priority
    private int getPriority(String severity) {

        switch (severity.toUpperCase()) {

            case "CRITICAL": return 1;
            case "HIGH": return 2;
            case "MEDIUM": return 3;
            case "LOW": return 4;

            default: return 5;
        }
    }

    // Register a new incident
    public void registerIncident(Incident incident) {

        incidents.add(incident);
        pendingIncidents.offer(incident);

        System.out.println("Incident registered successfully!");
    }

    // Restore an incident loaded from CSV
    public void addLoadedIncident(Incident incident) {

        if (incident == null) {
            return;
        }

        incidents.add(incident);

        // Only pending incidents enter the priority queue
        if ("PENDING".equalsIgnoreCase(incident.getStatus())) {

            pendingIncidents.offer(incident);
        }
    }

    // Get next priority incident
    public Incident getNextPriorityIncident() {

        return pendingIncidents.poll();
    }

    public int getTotalIncidents() {

        return incidents.size();
    }

    public int getPendingCount() {

        return pendingIncidents.size();
    }

    // Display pending incidents
    public void displayPriorityQueue() {

        PriorityQueue<Incident> temp =
            new PriorityQueue<>(pendingIncidents);

        System.out.println("\n--- PRIORITY QUEUE ---");

        while (!temp.isEmpty()) {

            Incident incident = temp.poll();

            System.out.println(
                "Incident ID: " + incident.getIncidentId()
                + " | Severity: " + incident.getSeverity()
            );
        }
    }

    // Automatically dispatch pending incidents
    public void dispatchPendingIncidents(
            DispatchManager dispatchManager) {

        ArrayList<Incident> batch = new ArrayList<>();

        while (!pendingIncidents.isEmpty()) {

            batch.add(pendingIncidents.poll());
        }

        System.out.println("\n--- AUTOMATIC DISPATCH ---");

        for (Incident incident : batch) {

            if (!incident.getStatus().equals("PENDING")) {
                continue;
            }

            System.out.println(
                "\nProcessing Incident: "
                + incident.getIncidentId()
            );

            boolean dispatched =
                dispatchManager.dispatch(incident);

            if (!dispatched) {

                pendingIncidents.offer(incident);
            }
        }
    }

    // Return all incidents
    public ArrayList<Incident> getIncidents() {

        return new ArrayList<>(incidents);
    }
}
