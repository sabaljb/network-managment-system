import java.io.*;
import java.util.*;

public class FileParser {
    public static List<NetworkDevice> parseDevices(String filePath) throws IOException {
        List<NetworkDevice> devices = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(",", 3);
                if (parts.length < 2) {
                    System.err.println("Invalid device entry: " + line);
                    continue;
                }
                String id = parts[0].trim();
                String type = parts[1].trim();
                String config = parts.length == 3 ? parts[2].trim() : null;
    
                NetworkDevice device = new NetworkDevice(id, type);
                if (config != null && config.startsWith("Config:")) {
                    device.setConfig(parseConfiguration(config));
                }
                devices.add(device);
            }
        }
        System.out.println("Successfully read " + devices.size() + " devices.");
        return devices;
    }

    private static DeviceConfiguration parseConfiguration(String configString) {
        configString = configString.replace("Config:{", "").replace("}", "");
        String[] settings = configString.split(";");
        String interfaceType = null, macAddress = null, ipv4Address = null, subnet = null;

        for (String setting : settings) {
            String[] keyValue = setting.split("=");
            if (keyValue.length != 2) continue; // Skip invalid settings

            String key = keyValue[0].trim();
            String value = keyValue[1].trim();

            switch (key) {
                case "Interface": interfaceType = value; break;
                case "MAC": macAddress = value; break;
                case "IPV4": ipv4Address = value; break;
                case "Subnet": subnet = value; break;
            }
        }

        return new DeviceConfiguration(interfaceType, macAddress, ipv4Address, subnet);
    }

    public static void parseConnections(String filePath, RouteManager routeManager, NetworkDeviceManager deviceManager) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts.length != 2) {
                System.err.println("Invalid connection entry: " + line);
                continue;
            }
            String sourceId = parts[0].trim();
            String destId = parts[1].trim();

            NetworkDevice source = deviceManager.getDeviceById(sourceId);
            NetworkDevice destination = deviceManager.getDeviceById(destId);

            if (source == null || destination == null) {
                System.err.println("Connection refers to unknown devices: " + line);
                continue;
            }
            routeManager.addRoute(source, destination, 1); // Default weight
        }
    }
    System.out.println("Successfully parsed connections.");
}

}
