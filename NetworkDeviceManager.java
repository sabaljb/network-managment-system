/**
 * This class acts as a manager class through which
 * the devices represented by NetworkDevice shall be
 * maintained. This class shall allow adding and
 * removing of devices, and also set configuration
 * for each device added to it. Any other class should use
 * this class to get the latest set of devices maintained
 * by the system.
 * Note: The list of devices should not be held in any
 * other class.
 */

 import java.util.*;
public class NetworkDeviceManager {
    private List<NetworkDevice> devices;

    public NetworkDeviceManager() {
        devices = new ArrayList<>();
    }

    public void addDevice(NetworkDevice device) {
        devices.add(device);
    }

    public void removeDevice(String deviceId) {
        devices.removeIf(device -> device.getId().equals(deviceId));
    }

    public void configureDevice(String deviceId, DeviceConfiguration config) {
        for(NetworkDevice device: devices) {
            if (device.getId().equals(deviceId)) {
                device.setConfig(config);
                break;
            }
        }

    }
    public NetworkDevice getDeviceById(String deviceId) {
        for (NetworkDevice device : devices) {
            if (device.getId().equals(deviceId)) {
                return device;
            }
        }
        return null; // Return null if the device isn't found
    }

    public List<NetworkDevice> getDevices() {
        return devices;
    }
}
