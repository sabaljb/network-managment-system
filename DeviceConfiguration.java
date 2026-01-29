public class DeviceConfiguration {
    private String interfaceType;
    private String macAddress;
    private String ipv4Address;
    private String subnetMask;

    public DeviceConfiguration(String interfaceType, String macAddress, String ipv4Address, String subnetMask) {
        this.interfaceType = interfaceType;
        this.macAddress = macAddress;
        this.ipv4Address = ipv4Address;
        this.subnetMask = subnetMask;
    }

    @Override
    public String toString() {
        return "Config:{Interface=" + interfaceType + ";MAC=" + macAddress + ";IPV4=" + ipv4Address + ";Subnet=" + subnetMask + "}";
    }
}
