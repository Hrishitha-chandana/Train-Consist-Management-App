import java.util.*;
import java.util.stream.Collectors;

/**
 * UC10: Count Total Seats in Train using reduce()
 */
public class TrainConsistManagementApp {

    // Bogie class
    static class Bogie {
        String name;
        int capacity;

        Bogie(String name, int capacity) {
            this.name = name;
            this.capacity = capacity;
        }

        @Override
        public String toString() {
            return name + " (Capacity: " + capacity + ")";
        }
    }

    public static void main(String[] args) {

        // Welcome Message
        System.out.println("=====================================");
        System.out.println(" Train Consist Management App ");
        System.out.println("=====================================");

        // ================= BASE DATA =================
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 54));
        bogies.add(new Bogie("First Class", 24));

        System.out.println("\nBogie List:");
        System.out.println(bogies);

        // ================= UC10 =================

        // Calculate total seating capacity
        int totalSeats = bogies.stream()
                .map(b -> b.capacity)          // extract capacity
                .reduce(0, Integer::sum);      // aggregate

        // Display result
        System.out.println("\nTotal Seating Capacity: " + totalSeats);

        // ================= END =================
        System.out.println("\nSystem ready for further operations...");
    }
}