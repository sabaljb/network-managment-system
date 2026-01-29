public class NetworkDevice {
    private String id;
    private String type;
    private DeviceConfiguration config;

    public NetworkDevice(String id, String type) {
        this.id = id;
        this.type = type;
        this.config = null;
    }

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public DeviceConfiguration getConfig() {
        return config;
    }

    public void setConfig(DeviceConfiguration config) {
        this.config = config;
    }

    @Override
    public String toString() {
        return id + " (" + type + ") " + (config != null ? config.toString() : "");
    }
}
