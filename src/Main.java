import java.util.*;

class Reservation {
    String guestName;
    String roomType;

    Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    void display() {
        System.out.println("Guest: " + guestName + ", Room: " + roomType);
    }
}

class BookingQueue {
    Queue<Reservation> queue = new LinkedList<>();

    void addRequest(Reservation r) {
        queue.add(r);
    }

    void showQueue() {
        for (Reservation r : queue) {
            r.display();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        BookingQueue bq = new BookingQueue();

        bq.addRequest(new Reservation("Alice", "Single Room"));
        bq.addRequest(new Reservation("Bob", "Double Room"));
        bq.addRequest(new Reservation("Charlie", "Suite Room"));

        bq.showQueue();
    }
}