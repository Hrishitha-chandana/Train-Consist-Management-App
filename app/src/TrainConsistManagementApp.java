import java.util.*;
import java.util.stream.Collectors;

/**
 * UC8: Filter Passenger Bogies using Streams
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

        // ================= UC7 (base data) =================
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 54));
        bogies.add(new Bogie("First Class", 24));

        System.out.println("\nOriginal Bogie List:");
        System.out.println(bogies);

        // ================= UC8 =================

        // Filter bogies with capacity > 60
        List<Bogie> filteredBogies = bogies.stream()
                .filter(b -> b.capacity > 60)
                .collect(Collectors.toList());

        // Display filtered result
        System.out.println("\nFiltered Bogies (Capacity > 60):");
        System.out.println(filteredBogies);

        // Verify original list unchanged
        System.out.println("\nOriginal Bogie List After Filtering (unchanged):");
        System.out.println(bogies);

        // ================= END =================
        System.out.println("\nSystem ready for further operations...");
    }
}