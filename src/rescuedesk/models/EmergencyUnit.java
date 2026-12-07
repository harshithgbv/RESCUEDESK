package rescuedesk.models;

public abstract class EmergencyUnit {

    private String unitId;
    private String location;
    private boolean available;

    public EmergencyUnit(String unitId, String location) {
        this.unitId = unitId;
        this.location = location;
        this.available = true;
    }

    public String getUnitId() {
        return unitId;
    }

    public String getLocation() {
        return location;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public abstract void respond();

    public void displayDetails() {
        System.out.println("Unit ID: " + unitId);
        System.out.println("Location: " + location);
        System.out.println("Available: " + available);
    }
}
