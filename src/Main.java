abstract class Room {
    String type;
    int price;
    int availableRooms;

    Room(String type, int price, int availableRooms) {
        this.type = type;
        this.price = price;
        this.availableRooms = availableRooms;
    }

    void display() {
        System.out.println("Room Type: " + type);
        System.out.println("Price: " + price);
        System.out.println("Available: " + availableRooms);
        System.out.println("----------------------");
    }
}

class SingleRoom extends Room {
    SingleRoom(int availableRooms) {
        super("Single Room", 1000, availableRooms);
    }
}

class DoubleRoom extends Room {
    DoubleRoom(int availableRooms) {
        super("Double Room", 2000, availableRooms);
    }
}

class SuiteRoom extends Room {
    SuiteRoom(int availableRooms) {
        super("Suite Room", 5000, availableRooms);
    }
}

public class Main {
    public static void main(String[] args) {
        Room r1 = new SingleRoom(5);
        Room r2 = new DoubleRoom(3);
        Room r3 = new SuiteRoom(2);

        r1.display();
        r2.display();
        r3.display();
    }
}