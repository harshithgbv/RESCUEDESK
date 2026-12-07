package rescuedesk.services;

import java.util.ArrayList;

import rescuedesk.interfaces.Dispatchable;
import rescuedesk.models.*;

public class DispatchManager implements Dispatchable {

    private ArrayList<EmergencyUnit> units;

    public DispatchManager() {
        units = new ArrayList<>();
    }

    public void addUnit(EmergencyUnit unit) {
        units.add(unit);
    }

    @Override
    public boolean dispatch(Incident incident) {

        for (EmergencyUnit unit : units) {

            if (unit.isAvailable()
                    && isSuitable(unit, incident)) {

                unit.setAvailable(false);

                incident.setAssignedUnit(unit);
                incident.setStatus("DISPATCHED");

                System.out.println("Incident dispatched successfully!");
                System.out.println("Assigned Unit: " + unit.getUnitId());

                unit.respond();

                return true;
            }
        }

        System.out.println("No suitable unit available!");
        incident.setStatus("PENDING");

        return false;
    }

    private boolean isSuitable(EmergencyUnit unit, Incident incident) {

        if (incident.getType().equalsIgnoreCase("MEDICAL")) {
            return unit instanceof Ambulance;
        }

        if (incident.getType().equalsIgnoreCase("FIRE")) {
            return unit instanceof FireEngine;
        }

        if (incident.getType().equalsIgnoreCase("SECURITY")) {
            return unit instanceof PoliceUnit;
        }

        return false;
    }

public void resolveIncident(Incident incident) {

	if (incident != null
	        && incident.getStatus().equals("DISPATCHED")
	        && incident.getAssignedUnit() != null) {

        EmergencyUnit unit = incident.getAssignedUnit();
        incident.setResolvedUnitId(unit.getUnitId());
        unit.setAvailable(true);

        incident.setStatus("RESOLVED");

        incident.setAssignedUnit(null);
        System.out.println("Verification after resolution:");
        System.out.println("Status: " + incident.getStatus());
        System.out.println("Assigned Unit: " + incident.getAssignedUnit());
        System.out.println("Resolved Unit: " + incident.getResolvedUnitId());

        System.out.println("Incident resolved successfully!");

        System.out.println("Unit " + unit.getUnitId()
                + " is now available.");

    } else {

        System.out.println("Incident cannot be resolved!");
    }
 }
public ArrayList<EmergencyUnit> getUnits() {
    return new ArrayList<>(units);
}

}
