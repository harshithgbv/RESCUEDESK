package rescuedesk.models;

public class Ambulance extends EmergencyUnit {

    public Ambulance(String unitId, String location) {
        super(unitId, location);
    }

    @Override
    public void respond() {
        System.out.println("Ambulance " + getUnitId()
                + " is responding to a medical emergency!");
    }
}
