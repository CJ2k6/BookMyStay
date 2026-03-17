import java.util.*;

class Reservation {
    String guestName;
    String roomType;

    Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

class RoomInventory {
    HashMap<String, Integer> inventory = new HashMap<>();

    void addRoom(String type, int count) {
        inventory.put(type, count);
    }

    int getAvailability(String type) {
        return inventory.getOrDefault(type, 0);
    }

    void reduceRoom(String type) {
        inventory.put(type, inventory.get(type) - 1);
    }
}

class BookingQueue {
    Queue<Reservation> queue = new LinkedList<>();

    void addRequest(Reservation r) {
        queue.add(r);
    }

    Reservation getNext() {
        return queue.poll();
    }
}

class BookingService {
    RoomInventory inventory;
    Set<String> assignedRooms = new HashSet<>();
    int roomIdCounter = 1;

    BookingService(RoomInventory inventory) {
        this.inventory = inventory;
    }

    void process(BookingQueue bq) {
        while (true) {
            Reservation r = bq.getNext();
            if (r == null) break;

            if (inventory.getAvailability(r.roomType) > 0) {
                String roomId = r.roomType + "-" + roomIdCounter++;
                assignedRooms.add(roomId);
                inventory.reduceRoom(r.roomType);

                System.out.println("Confirmed: " + r.guestName +
                        " -> " + roomId);
            } else {
                System.out.println("Failed: " + r.guestName +
                        " (No rooms available)");
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        RoomInventory ri = new RoomInventory();
        ri.addRoom("Single Room", 2);
        ri.addRoom("Double Room", 1);

        BookingQueue bq = new BookingQueue();
        bq.addRequest(new Reservation("Cyrus", "Single Room"));
        bq.addRequest(new Reservation("Joshua", "Single Room"));
        bq.addRequest(new Reservation("525", "Single Room"));
        bq.addRequest(new Reservation("RA24", "Double Room"));

        BookingService bs = new BookingService(ri);
        bs.process(bq);
    }
}