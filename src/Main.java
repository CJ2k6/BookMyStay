import java.util.*;

class AddOnService {
    String name;
    int price;

    AddOnService(String name, int price) {
        this.name = name;
        this.price = price;
    }
}

class AddOnServiceManager {
    HashMap<String, List<AddOnService>> serviceMap = new HashMap<>();

    void addService(String reservationId, AddOnService service) {
        serviceMap.putIfAbsent(reservationId, new ArrayList<>());
        serviceMap.get(reservationId).add(service);
    }

    int getTotalCost(String reservationId) {
        int total = 0;
        List<AddOnService> list = serviceMap.getOrDefault(reservationId, new ArrayList<>());
        for (AddOnService s : list) {
            total += s.price;
        }
        return total;
    }

    void displayServices(String reservationId) {
        List<AddOnService> list = serviceMap.getOrDefault(reservationId, new ArrayList<>());
        for (AddOnService s : list) {
            System.out.println(s.name + " - " + s.price);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        AddOnServiceManager manager = new AddOnServiceManager();

        String resId1 = "Single Room-1";

        manager.addService(resId1, new AddOnService("Breakfast", 200));
        manager.addService(resId1, new AddOnService("WiFi", 100));
        manager.addService(resId1, new AddOnService("Extra Bed", 500));

        System.out.println("Services for " + resId1 + ":");
        manager.displayServices(resId1);

        System.out.println("Total Add-On Cost: " + manager.getTotalCost(resId1));
    }
}