package device.borrowing;

public class Router extends Device {
    private final String wifiName;
    private final int maxSpeed;

    public Router(String deviceName, int id, String wifiName, int maxSpeed) {
        super(deviceName, id);
        this.wifiName = wifiName;
        this.maxSpeed = maxSpeed;

    }

    public String getWifiName() {
        return wifiName;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    @Override
    public String getInfo() {
        String info = super.getInfo();
        return ("Loại wifi: " + wifiName + " Tốc độ: " + maxSpeed + " " + info);
    }

    @Override
    public String checkStatus() {
        return ("Đã kiểm tra Wifi và tốc độ");
    }
}
