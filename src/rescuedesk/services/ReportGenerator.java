package rescuedesk.services;

import java.util.ArrayList;
import rescuedesk.models.Incident;

public class ReportGenerator {

    public int getTotalIncidents(ArrayList<Incident> incidents) {
        return incidents.size();
    }

    public int getPendingCount(ArrayList<Incident> incidents) {
        int count = 0;

        for (Incident incident : incidents) {
            if (incident.getStatus().equals("PENDING")) {
                count++;
            }
        }

        return count;
    }

    public int getDispatchedCount(ArrayList<Incident> incidents) {
        int count = 0;

        for (Incident incident : incidents) {
            if (incident.getStatus().equals("DISPATCHED")) {
                count++;
            }
        }

        return count;
    }

    public int getResolvedCount(ArrayList<Incident> incidents) {
        int count = 0;

        for (Incident incident : incidents) {
            if (incident.getStatus().equals("RESOLVED")) {
                count++;
            }
        }

        return count;
    }

    public void displayReport(ArrayList<Incident> incidents) {
        System.out.println("\n===== RESCUEDESK REPORT =====");

        System.out.println("Total Incidents: "
                + getTotalIncidents(incidents));

        System.out.println("Pending Incidents: "
                + getPendingCount(incidents));

        System.out.println("Dispatched Incidents: "
                + getDispatchedCount(incidents));

        System.out.println("Resolved Incidents: "
                + getResolvedCount(incidents));
    }
}