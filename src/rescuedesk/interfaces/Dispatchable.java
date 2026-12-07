package rescuedesk.interfaces;

import rescuedesk.models.Incident;

public interface Dispatchable {

    boolean dispatch(Incident incident);
}
