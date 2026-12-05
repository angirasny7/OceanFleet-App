
import java.util.List;
import java.util.Scanner;

/*
 * Provides a console-based interface for managing vessel performance records.
 * Separates input, search, and display operations into reusable methods.
 */
public class UserInterface {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        VesselUtil vesselUtil = new VesselUtil();

        // Accept the number of vessels
        int numberOfVessels = Integer.parseInt(scanner.nextLine());

        // Read and store vessel details
        addVessels(scanner, vesselUtil, numberOfVessels);

        // Search for a vessel using its ID
        searchVessel(scanner, vesselUtil);

        // Display vessels having the highest average speed
        displayHighPerformanceVessels(vesselUtil);

        scanner.close();
    }

    // Reads vessel details and adds them to the vessel list
    private static void addVessels(
            Scanner scanner, VesselUtil vesselUtil, int numberOfVessels) {

        for (int i = 0; i < numberOfVessels; i++) {

            String input = scanner.nextLine();
            String[] details = input.split(":");

            String vesselId = details[0];
            String vesselName = details[1];
            double averageSpeed = Double.parseDouble(details[2]);
            String vesselType = details[3];

            Vessel vessel = new Vessel(
                    vesselId, vesselName, averageSpeed, vesselType
            );

            vesselUtil.addVesselPerformance(vessel);
        }
    }

    // Searches for a vessel and displays its details if found
    private static void searchVessel(
            Scanner scanner, VesselUtil vesselUtil) {

        String searchId = scanner.nextLine();
        Vessel searchedVessel = vesselUtil.getVesselById(searchId);

        if (searchedVessel != null) {
            displayVessel(searchedVessel);
        } else {
            System.out.println("Vessel Id " + searchId + " not found");
        }
    }

    // Displays all vessels having the highest average speed
    private static void displayHighPerformanceVessels(
            VesselUtil vesselUtil) {

        System.out.println("High performance vessels are");

        List<Vessel> highPerformanceVessels =
                vesselUtil.getHighPerformanceVessels();

        for (Vessel vessel : highPerformanceVessels) {
            displayVessel(vessel);
        }
    }

    // Displays vessel details in the required output format
    private static void displayVessel(Vessel vessel) {

        System.out.println(
                vessel.getVesselId() + " | "
                        + vessel.getVesselName() + " | "
                        + vessel.getVesselType() + " | "
                        + vessel.getAverageSpeed() + " knots"
        );
    }
}
