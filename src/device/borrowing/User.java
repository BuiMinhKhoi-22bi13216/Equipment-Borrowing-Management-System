package device.borrowing;

public class User {
    private final  String name;
    private final String email;
    private int borrowCount;
    private final static int MAX_BORROW = 3;
    private final Device[] devices = new Device[MAX_BORROW];

    public User(String email, String name) {
        this.email = email;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getBorrowCount() {
        return borrowCount;
    }

    private int findDevice(Device device) {
        for (int i = 0 ; i < borrowCount; i++) {
            if (devices[i] == device) {
                return i;

            }
        }    return -1;

    }

    public void borrowOne(Device device) {
        if (borrowCount >= MAX_BORROW) {
        System.out.println(name + " không thể mượn thêm");

        } else if (!device.isAvailable()) {
            System.out.println(name + " không mượn được " + device.getDeviceName() + ". Thiết bị đã có người mượn");

        } else {
            devices[borrowCount] = device;
            borrowCount += 1;
            device.borrow();
            System.out.println(name + " đã mượn " + device.getDeviceName());

        }

    }
    public String getInfo() {
        return name + " - " + email + " -" + " đang mượn: " + borrowCount;
    }

    public void returnOne(Device device) {
            int index = findDevice(device);

            if (index == -1) {
                System.out.println(name + " không giữ " + device.getDeviceName());
            } else {
                int last = borrowCount - 1;
                devices[index] = devices[last];
                devices[last] = null;
                borrowCount -= 1;
                device.returnDevice();
                System.out.println(name + " đã trả " + device.getDeviceName());
            }
        }


    public void printDevices() {
        if (borrowCount == 0) {
            System.out.println(name + " chưa mượn thiết bị nào");
            return;
        }
        System.out.println(name + " đang giữ:");
        for (int i = 0; i < borrowCount; i++) {
            System.out.println("- " + devices[i].getDeviceName());
        }
    }

}

