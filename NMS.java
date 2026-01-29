/**
 * This is the primary class of the system.
 * It will be used to launch the system and perform
 * the necessary actions, like adding devices,
 * removing devices, getting optimal route between
 * devices, filtering and searching for devices,
 * creating alerts etc. 
 * NOTE: DO NOT MOVE THIS CLASS TO ANY PACKAGE.
 *
 */
import java.io.File;
import java.util.*;

public class NMS {

    public static void main(String[] args) {
        // Check if the correct number of arguments is provided
        if (args.length < 4) {
            System.err.println("Usage: java -cp . NMS devices.txt connections.txt PC8 L2");
            System.exit(1); // Exit if arguments are incorrect
        }

        System.out.println("Arguments received:");
        for (int i = 0; i < args.length; i++) {
            System.out.println("Arg " + i + ": " + args[i]);
        }

        String devicesFilePath = args[0];
        String connectionsFilePath = args[1];
        String startDeviceId = args[2];
        String endDeviceId = args[3];

        // Check if devices file exists
        File devicesFile = new File(devicesFilePath);
        if (!devicesFile.exists()) {
            System.out.println("Error: " + devicesFilePath + " not found.");
            System.exit(1); // Exit if devices file is not found
        }

        // Check if connections file exists
        File connectionsFile = new File(connectionsFilePath);
        if (!connectionsFile.exists()) {
            System.out.println("Error: " + connectionsFilePath + " not found.");
            System.exit(1); // Exit if connections file is not found
        }

        try {
            // Record start time for the entire operation
            long totalStartTime = System.nanoTime();

            long parseDevicesStartTime = System.nanoTime();
            List<NetworkDevice> devices = FileParser.parseDevices(devicesFilePath);
            long parseDevicesEndTime = System.nanoTime();
            System.out.println("Time to parse devices: " + (parseDevicesEndTime - parseDevicesStartTime) + " ns");

            // Add devices to the manager
            NetworkDeviceManager deviceManager = new NetworkDeviceManager();
            for (NetworkDevice device : devices) {
                deviceManager.addDevice(device);
            }

            // Parse connections and add routes
            RouteManager routeManager = new RouteManager();
            for (NetworkDevice device : devices) {
                routeManager.addDevice(device);
            }
            long parseConnectionsStartTime = System.nanoTime();
            FileParser.parseConnections(connectionsFilePath, routeManager, deviceManager);
            long parseConnectionsEndTime = System.nanoTime();
            System.out.println("Time to parse connections: " + (parseConnectionsEndTime - parseConnectionsStartTime) + " ns");

            // Check if the start and end devices exist in the device manager
            NetworkDevice startDevice = deviceManager.getDeviceById(startDeviceId);
            if (startDevice == null) {
                System.out.println("Error: Start device " + startDeviceId + " not found.");
                System.exit(1); // Exit if start device does not exist
            }

            NetworkDevice endDevice = deviceManager.getDeviceById(endDeviceId);
            if (endDevice == null) {
                System.out.println("Error: End device " + endDeviceId + " not found.");
                System.exit(1); // Exit if end device does not exist
            }

            // Calculate the optimal route
            long routeCalculationStartTime = System.nanoTime();
            List<NetworkDevice> optimalRoute = routeManager.getOptimalRoute(startDevice, endDevice);
            long routeCalculationEndTime = System.nanoTime();
            System.out.println("Time to calculate optimal route: " + (routeCalculationEndTime - routeCalculationStartTime) + " ns");

            // Output the optimal route or error if no route is found
            if (optimalRoute != null && !optimalRoute.isEmpty()) {
                System.out.print("Optimal route from " + startDeviceId + " to " + endDeviceId + ": ");
                for (int i = 0; i < optimalRoute.size(); i++) {
                    System.out.print(optimalRoute.get(i).getId());
                    if (i < optimalRoute.size() - 1) {
                        System.out.print(" -> ");
                    }
                }
                System.out.println();
            } else {
                System.out.println("No route found from " + startDeviceId + " to " + endDeviceId + ".");
            }

            // Record total execution time
            long totalEndTime = System.nanoTime();
            System.out.println("Total execution time: " + (totalEndTime - totalStartTime) + " ns");

        } catch (Exception e) {
            // Catch and print any exceptions that occur during execution
            e.printStackTrace();
        }
    }
}
