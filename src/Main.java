import java.util.*;

abstract class Room {
    String type;
    int price;

    Room(String type, int price) {
        this.type = type;
        this.price = price;
    }

    void display() {
        System.out.println(type + " - Price: " + price);
    }
}

class SingleRoom extends Room {
    SingleRoom() {
        super("Single Room", 1000);
    }
}

class DoubleRoom extends Room {
    DoubleRoom() {
        super("Double Room", 2000);
    }
}

class SuiteRoom extends Room {
    SuiteRoom() {
        super("Suite Room", 5000);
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
}

class SearchService {
    RoomInventory inventory;
    List<Room> rooms;

    SearchService(RoomInventory inventory, List<Room> rooms) {
        this.inventory = inventory;
        this.rooms = rooms;
    }

    void search() {
        for (Room r : rooms) {
            if (inventory.getAvailability(r.type) > 0) {
                r.display();
                System.out.println("Available: " + inventory.getAvailability(r.type));
                System.out.println("----------------------");
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        RoomInventory ri = new RoomInventory();
        ri.addRoom("Single Room", 5);
        ri.addRoom("Double Room", 0);
        ri.addRoom("Suite Room", 2);

        List<Room> rooms = new ArrayList<>();
        rooms.add(new SingleRoom());
        rooms.add(new DoubleRoom());
        rooms.add(new SuiteRoom());

        SearchService ss = new SearchService(ri, rooms);

        ss.search();
    }
}