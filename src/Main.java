import java.util.HashMap;

class RoomInventory {
    HashMap<String, Integer> inventory = new HashMap<>();

    void addRoom(String type, int count) {
        inventory.put(type, count);
    }

    void updateRoom(String type, int count) {
        inventory.put(type, count);
    }

    int getAvailability(String type) {
        return inventory.getOrDefault(type, 0);
    }

    void display() {
        for (String type : inventory.keySet()) {
            System.out.println(type + " : " + inventory.get(type));
        }
    }
}

public class Main {
    public static void main(String[] args) {
        RoomInventory ri = new RoomInventory();

        ri.addRoom("Single Room", 5);
        ri.addRoom("Double Room", 3);
        ri.addRoom("Suite Room", 2);

        ri.display();

        ri.updateRoom("Single Room", 4);

        System.out.println("After Update:");
        ri.display();
    }
}