import java.io.*;
import java.util.*;

class RoomInventory implements Serializable {
    HashMap<String, Integer> inventory = new HashMap<>();

    void addRoom(String type, int count) {
        inventory.put(type, count);
    }

    void display() {
        for (String type : inventory.keySet()) {
            System.out.println(type + " : " + inventory.get(type));
        }
    }
}

class BookingHistory implements Serializable {
    List<String> history = new ArrayList<>();

    void add(String record) {
        history.add(record);
    }

    void display() {
        for (String s : history) {
            System.out.println(s);
        }
    }
}

class PersistenceService {
    void save(RoomInventory ri, BookingHistory bh) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("data.ser"));
            oos.writeObject(ri);
            oos.writeObject(bh);
            oos.close();
        } catch (Exception e) {
            System.out.println("Save error");
        }
    }

    Object[] load() {
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream("data.ser"));
            RoomInventory ri = (RoomInventory) ois.readObject();
            BookingHistory bh = (BookingHistory) ois.readObject();
            ois.close();
            return new Object[]{ri, bh};
        } catch (Exception e) {
            System.out.println("Load error");
            return null;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        PersistenceService ps = new PersistenceService();

        RoomInventory ri = new RoomInventory();
        BookingHistory bh = new BookingHistory();

        ri.addRoom("Single Room", 2);
        bh.add("Alice -> Single Room-1");

        ps.save(ri, bh);

        Object[] data = ps.load();
        if (data != null) {
            RoomInventory loadedRI = (RoomInventory) data[0];
            BookingHistory loadedBH = (BookingHistory) data[1];

            System.out.println("Recovered Inventory:");
            loadedRI.display();

            System.out.println("Recovered History:");
            loadedBH.display();
        }
    }
}