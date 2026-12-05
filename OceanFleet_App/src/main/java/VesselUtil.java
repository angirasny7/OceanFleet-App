
import java.util.ArrayList;
import java.util.List;

/*
 * Manages vessel performance records in the OceanFleet system.
 * Stores Vessel objects using a List collection.
 */
public class VesselUtil {

    // List to maintain all vessel performance records
    private List<Vessel> vesselList;

    // Default constructor initializes an empty vessel list
    public VesselUtil() {
        this.vesselList = new ArrayList<>();
    }

    // Returns the list of vessel records
    public List<Vessel> getVesselList() {
        return vesselList;
    }

    // Updates the vessel list
    public void setVesselList(List<Vessel> vesselList) {
        this.vesselList = vesselList;
    }

    // Adds a new vessel performance record to the list
    public void addVesselPerformance(Vessel vessel) {
        vesselList.add(vessel);
    }

    // Finds a vessel using its ID and returns null if no matching vessel exists
    public Vessel getVesselById(String vesselId) {
        for (Vessel vessel : vesselList) {
            if (vessel.getVesselId().equals(vesselId)) {
                return vessel;
            }
        }

        return null;
    }
}
