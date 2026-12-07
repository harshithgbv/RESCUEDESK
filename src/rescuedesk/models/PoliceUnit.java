package rescuedesk.models;

public class PoliceUnit extends EmergencyUnit {

    public PoliceUnit(String unitId, String location) {
        super(unitId, location);
    }

    @Override
    public void respond() {
        System.out.println("Police Unit " + getUnitId()
                + " is responding to a security emergency!");
    }
}
