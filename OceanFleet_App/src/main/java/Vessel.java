
/*
 * Represents a vessel in the OceanFleet system.
 * Stores vessel details such as ID, name, average speed, and type.
 */
public class Vessel {

    // Unique identifier assigned to the vessel
    private String vesselId;

    // Name of the vessel
    private String vesselName;

    // Average speed of the vessel in knots
    private double averageSpeed;

    // Type of vessel (Cargo, Tanker, Cruise, etc.)
    private String vesselType;

    // Default constructor to create a Vessel object without initial values
    public Vessel() {
    }

    // Parameterized constructor to initialize all vessel attributes
    public Vessel(String vesselId, String vesselName, double averageSpeed, String vesselType) {
        this.vesselId = vesselId;
        this.vesselName = vesselName;
        this.averageSpeed = averageSpeed;
        this.vesselType = vesselType;
    }

    // Returns the vessel ID
    public String getVesselId() {
        return vesselId;
    }

    // Updates the vessel ID
    public void setVesselId(String vesselId) {
        this.vesselId = vesselId;
    }

    // Returns the vessel name
    public String getVesselName() {
        return vesselName;
    }

    // Updates the vessel name
    public void setVesselName(String vesselName) {
        this.vesselName = vesselName;
    }

    // Returns the average speed of the vessel
    public double getAverageSpeed() {
        return averageSpeed;
    }

    // Updates the average speed of the vessel
    public void setAverageSpeed(double averageSpeed) {
        this.averageSpeed = averageSpeed;
    }

    // Returns the vessel type
    public String getVesselType() {
        return vesselType;
    }

    // Updates the vessel type
    public void setVesselType(String vesselType) {
        this.vesselType = vesselType;
    }
}
