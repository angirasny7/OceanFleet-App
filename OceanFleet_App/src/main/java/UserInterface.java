
import java.util.List;
import java.util.Scanner;

/*
 * Provides a console-based interface for managing vessel performance records.
 * Accepts vessel details, searches by ID, and displays high-performance vessels.
 */
public class UserInterface {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        VesselUtil vesselUtil = new VesselUtil();

        // Accept the number of vessels
        int numberOfVessels = Integer.parseInt(scanner.nextLine());

        // Read and store vessel details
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

        // Search for a vessel using its ID
        String searchId = scanner.nextLine();
        Vessel searchedVessel = vesselUtil.getVesselById(searchId);

        if (searchedVessel != null) {
            displayVessel(searchedVessel);
        } else {
            System.out.println("Vessel Id " + searchId + " not found");
        }

        // Display all vessels with the highest average speed
        System.out.println("High performance vessels are");

        List<Vessel> highPerformanceVessels =
                vesselUtil.getHighPerformanceVessels();

        for (Vessel vessel : highPerformanceVessels) {
            displayVessel(vessel);
        }

        scanner.close();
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
