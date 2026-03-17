import java.util.*;

class RoomInventory {
    HashMap<String, Integer> inventory = new HashMap<>();

    void addRoom(String type, int count) {
        inventory.put(type, count);
    }

    void increaseRoom(String type) {
        inventory.put(type, inventory.get(type) + 1);
    }

    void reduceRoom(String type) {
        inventory.put(type, inventory.get(type) - 1);
    }

    int getAvailability(String type) {
        return inventory.getOrDefault(type, 0);
    }
}

class BookingRecord {
    String reservationId;
    String roomType;

    BookingRecord(String reservationId, String roomType) {
        this.reservationId = reservationId;
        this.roomType = roomType;
    }
}

class BookingHistory {
    HashMap<String, BookingRecord> history = new HashMap<>();

    void add(BookingRecord r) {
        history.put(r.reservationId, r);
    }

    BookingRecord get(String id) {
        return history.get(id);
    }

    void remove(String id) {
        history.remove(id);
    }
}

class CancellationService {
    RoomInventory inventory;
    BookingHistory history;
    Stack<String> rollbackStack = new Stack<>();

    CancellationService(RoomInventory inventory, BookingHistory history) {
        this.inventory = inventory;
        this.history = history;
    }

    void cancel(String reservationId) {
        BookingRecord r = history.get(reservationId);

        if (r == null) {
            System.out.println("Invalid reservation");
            return;
        }

        rollbackStack.push(reservationId);

        inventory.increaseRoom(r.roomType);

        history.remove(reservationId);

        System.out.println("Cancelled: " + reservationId);
    }
}

public class Main {
    public static void main(String[] args) {
        RoomInventory ri = new RoomInventory();
        ri.addRoom("Single Room", 1);

        BookingHistory bh = new BookingHistory();
        bh.add(new BookingRecord("Single Room-1", "Single Room"));

        CancellationService cs = new CancellationService(ri, bh);

        cs.cancel("Single Room-1");
        cs.cancel("Single Room-2");
    }
}