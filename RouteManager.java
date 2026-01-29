/**
 * This class primarily does the calculation of
 * routes between devices. The actions will be based
 * on the devices added to a particular route.
 * The devices added here should be a subset of the ones
 * added to the NetworkDeviceManager. You shouldn't add
 * a device to the RouteManager if they aren't in the
 * NetworkDeviceManager. 
 */
import java.util.*;
public class RouteManager {
    private Map<String, NetworkDevice> devicesMap;
    private Map<NetworkDevice, Map<NetworkDevice, Integer>> routes;

    public RouteManager() {
        devicesMap = new HashMap<>();
        routes = new HashMap<>();
    }

    public void addDevice(NetworkDevice device) {
        devicesMap.put(device.getId(), device);
        routes.putIfAbsent(device, new HashMap<>());
    }

    public void addRoute(NetworkDevice source, NetworkDevice destination, int weight) {
        routes.get(source).put(destination, weight);
        routes.get(destination).put(source, weight);
    }

    public List<NetworkDevice> getOptimalRoute(NetworkDevice source, NetworkDevice destination) {
        Map<NetworkDevice, NetworkDevice> previous = new HashMap<>();
    Queue<NetworkDevice> queue = new LinkedList<>();
    Set<NetworkDevice> visited = new HashSet<>();

    queue.add(source);
    visited.add(source);

    while (!queue.isEmpty()) {
        NetworkDevice current = queue.poll();

        if (current.equals(destination)) {
            // Build the path from source to destination
            List<NetworkDevice> path = new ArrayList<>();
            for (NetworkDevice at = destination; at != null; at = previous.get(at)) {
                path.add(at);
            }
            Collections.reverse(path);
            return path;
        }

        for (NetworkDevice neighbor : routes.get(current).keySet()) {
            if (!visited.contains(neighbor)) {
                queue.add(neighbor);
                visited.add(neighbor);
                previous.put(neighbor, current);
            }
        }
    }
    // Return an empty list if no path is found
    return new ArrayList<>();
}
}
