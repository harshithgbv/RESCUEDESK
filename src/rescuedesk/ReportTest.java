
package rescuedesk;

import rescuedesk.models.*;
import rescuedesk.services.*;

public class ReportTest {

    public static void main(String[] args) {

        IncidentManager incidentManager = new IncidentManager();
        DispatchManager dispatchManager = new DispatchManager();
        ReportGenerator report = new ReportGenerator();

        // Add emergency units
        dispatchManager.addUnit(
            new Ambulance("AMB-101", "Mysuru"));

        dispatchManager.addUnit(
            new FireEngine("FIR-201", "Mysuru"));

        // Register incidents
        incidentManager.registerIncident(
            new Incident(1001, "Road accident",
                "MEDICAL", "CRITICAL"));

        incidentManager.registerIncident(
            new Incident(1002, "Building fire",
                "FIRE", "HIGH"));

        // Dispatch incidents
        incidentManager.dispatchPendingIncidents(
            dispatchManager);

        // Display dashboard statistics
        System.out.println("\n===== RESCUEDESK DASHBOARD =====");

        System.out.println("Total Incidents: "
            + report.getTotalIncidents(
                incidentManager.getIncidents()));

        System.out.println("Pending: "
            + report.getPendingCount(
                incidentManager.getIncidents()));

        System.out.println("Dispatched: "
            + report.getDispatchedCount(
                incidentManager.getIncidents()));

        System.out.println("Resolved: "
            + report.getResolvedCount(
                incidentManager.getIncidents()));

        System.out.println("Total Units: "
            + dispatchManager.getUnits().size());
    }
}
