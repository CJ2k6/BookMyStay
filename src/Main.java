import java.util.*;

class RoomInventory {
    HashMap<String, Integer> inventory = new HashMap<>();

    void addRoom(String type, int count) {
        inventory.put(type, count);
    }

    synchronized boolean bookRoom(String type) {
        int available = inventory.getOrDefault(type, 0);
        if (available > 0) {
            inventory.put(type, available - 1);
            return true;
        }
        return false;
    }
}

class BookingTask extends Thread {
    RoomInventory inventory;
    String guestName;
    String roomType;

    BookingTask(RoomInventory inventory, String guestName, String roomType) {
        this.inventory = inventory;
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public void run() {
        if (inventory.bookRoom(roomType)) {
            System.out.println(guestName + " booked " + roomType);
        } else {
            System.out.println(guestName + " failed to book " + roomType);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        RoomInventory ri = new RoomInventory();
        ri.addRoom("Single Room", 1);

        Thread t1 = new BookingTask(ri, "Alice", "Single Room");
        Thread t2 = new BookingTask(ri, "Bob", "Single Room");

        t1.start();
        t2.start();
    }
}