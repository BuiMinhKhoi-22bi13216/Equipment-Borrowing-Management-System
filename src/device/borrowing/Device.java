package device.borrowing;

public abstract class Device implements Borrowable {
    private final String deviceName;
    private final int id;
    private boolean available = true;

    public Device(String deviceName, int id) {
        this.deviceName = deviceName;
        this.id = id;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public int getId() {
        return id;
    }

    public boolean isAvailable() {
        return available;
    }

    public String getInfo() {
        return ("Máy: " + deviceName + " Máy số: " + id + " Máy có thể cho muợn: " + available);
    }

    public abstract String checkStatus();

    @Override
    public void borrow() {
        if (available) {
            available = false;

        } else {
           System.out.println("Thiết bị đã được mượn");
        }

    }

    @Override
    public void returnDevice() {
        if (!available) {
            available = true;
        } else {
            System.out.println("Không có thiết bị để trả");
        }
    }
}
