import java.util.*;

class InvalidBookingException extends Exception {
    InvalidBookingException(String message) {
        super(message);
    }
}

class RoomInventory {
    HashMap<String, Integer> inventory = new HashMap<>();

    void addRoom(String type, int count) {
        inventory.put(type, count);
    }

    int getAvailability(String type) {
        return inventory.getOrDefault(type, -1);
    }

    void reduceRoom(String type) {
        inventory.put(type, inventory.get(type) - 1);
    }
}

class Validator {
    RoomInventory inventory;

    Validator(RoomInventory inventory) {
        this.inventory = inventory;
    }

    void validate(String roomType) throws InvalidBookingException {
        if (!inventory.inventory.containsKey(roomType)) {
            throw new InvalidBookingException("Invalid room type");
        }

        if (inventory.getAvailability(roomType) <= 0) {
            throw new InvalidBookingException("No rooms available");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        RoomInventory ri = new RoomInventory();
        ri.addRoom("Single Room", 1);

        Validator v = new Validator(ri);

        try {
            String request = "Single Room";
            v.validate(request);
            ri.reduceRoom(request);
            System.out.println("Booking successful");

            v.validate(request);
            ri.reduceRoom(request);
        } catch (InvalidBookingException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}