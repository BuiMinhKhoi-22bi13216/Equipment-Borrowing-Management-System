package device.borrowing;

public class Laptop extends Device {
    private final String ram;
    private final String cpu;

    public Laptop(String deviceName, int id, String ram, String cpu) {
        super(deviceName, id);
        this.ram = ram;
        this.cpu = cpu;
    }

    public String getRam() {
        return ram;
    }

    public String getCpu() {
        return cpu;
    }

    @Override
    public String getInfo() {
        String info = super.getInfo();
        return ("Chip CPU: " + cpu + " RAM: " + ram + " " + info);
    }

    @Override
    public String checkStatus() {
        return ("Đã kiểm tra CPU và RAM");
    }
}
