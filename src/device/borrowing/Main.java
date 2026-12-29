package device.borrowing;

public class Main {
    public static void main(String[] args) {
        User a = new User("an@example.com", "An");
        User b = new User("binh@example.com", "Bình");
        Device laptop = new Laptop("Dell", 1, "16GB", "Intel i7");
        Device router = new Router("TP-Link", 2, "Wifi 6", 180);
        Device[] devices = {laptop, router};

        a.borrowOne(laptop);
        b.borrowOne(laptop);
        a.borrowOne(router);
        a.returnOne(laptop);















    }
}
