
package rescuedesk.models;

public class Incident {

    private int incidentId;
    private String description;
    private String type;
    private String severity;
    private String status;
    private String resolvedUnitId;
    private EmergencyUnit assignedUnit;

    // Normal constructor for new incidents
    public Incident(int incidentId, String description,
                    String type, String severity) {

        this.incidentId = incidentId;
        this.description = description;
        this.type = type;
        this.severity = severity;
        this.status = "PENDING";
        this.assignedUnit = null;
        this.resolvedUnitId = null;
    }

    // Constructor for restoring incidents from CSV
    public Incident(int incidentId, String description,
                    String type, String severity,
                    String status, String resolvedUnitId,
                    EmergencyUnit assignedUnit) {

        this.incidentId = incidentId;
        this.description = description;
        this.type = type;
        this.severity = severity;
        this.status = status;
        this.resolvedUnitId = resolvedUnitId;
        this.assignedUnit = assignedUnit;
    }

    public int getIncidentId() {
        return incidentId;
    }

    public String getDescription() {
        return description;
    }

    public String getType() {
        return type;
    }

    public String getSeverity() {
        return severity;
    }

    public String getStatus() {
        return status;
    }

    public String getResolvedUnitId() {
        return resolvedUnitId;
    }

    public EmergencyUnit getAssignedUnit() {
        return assignedUnit;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setAssignedUnit(EmergencyUnit assignedUnit) {
        this.assignedUnit = assignedUnit;
    }

    public void setResolvedUnitId(String resolvedUnitId) {
        this.resolvedUnitId = resolvedUnitId;
    }

    public void displayIncident() {

        System.out.println("Incident ID: " + incidentId);
        System.out.println("Description: " + description);
        System.out.println("Type: " + type);
        System.out.println("Severity: " + severity);
        System.out.println("Status: " + status);

        if (assignedUnit != null) {
            System.out.println("Assigned Unit: "
                    + assignedUnit.getUnitId());

        } else if (resolvedUnitId != null) {
            System.out.println("Resolved By Unit: "
                    + resolvedUnitId);

        } else {
            System.out.println("Assigned Unit: Not assigned");
        }
    }
}
