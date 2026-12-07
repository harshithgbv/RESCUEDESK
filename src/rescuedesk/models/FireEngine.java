package rescuedesk.models;

public class FireEngine extends EmergencyUnit {

    public FireEngine(String unitId, String location) {
        super(unitId, location);
    }

    @Override
    public void respond() {
        System.out.println("Fire Engine " + getUnitId()
                + " is responding to a fire emergency!");
    }
}
