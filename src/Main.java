import java.util.*;

class Reservation {
    String guestName;
    String roomId;

    Reservation(String guestName, String roomId) {
        this.guestName = guestName;
        this.roomId = roomId;
    }

    void display() {
        System.out.println("Guest: " + guestName + ", Room: " + roomId);
    }
}

class BookingHistory {
    List<Reservation> history = new ArrayList<>();

    void add(Reservation r) {
        history.add(r);
    }

    List<Reservation> getAll() {
        return history;
    }
}

class BookingReportService {
    BookingHistory history;

    BookingReportService(BookingHistory history) {
        this.history = history;
    }

    void showAllBookings() {
        for (Reservation r : history.getAll()) {
            r.display();
        }
    }

    int totalBookings() {
        return history.getAll().size();
    }
}

public class Main {
    public static void main(String[] args) {
        BookingHistory bh = new BookingHistory();

        bh.add(new Reservation("Alice", "Single Room-1"));
        bh.add(new Reservation("Bob", "Double Room-1"));
        bh.add(new Reservation("Charlie", "Suite Room-1"));

        BookingReportService brs = new BookingReportService(bh);

        System.out.println("Booking History:");
        brs.showAllBookings();

        System.out.println("Total Bookings: " + brs.totalBookings());
    }
}