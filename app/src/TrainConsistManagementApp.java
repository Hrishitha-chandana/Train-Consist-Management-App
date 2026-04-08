import java.util.*;

/**
 * UC7: Sort Bogies by Capacity using Comparator
 */
public class TrainConsistManagementApp {

    // Bogie class (custom object)
    static class Bogie {
        String name;
        int capacity;

        // Constructor
        Bogie(String name, int capacity) {
            this.name = name;
            this.capacity = capacity;
        }

        // toString() for printing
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

        // ================= UC7 =================

        // Create list of Bogie objects
        List<Bogie> bogies = new ArrayList<>();

        // Add passenger bogies
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 54));
        bogies.add(new Bogie("First Class", 24));

        // Display before sorting
        System.out.println("\nBefore Sorting:");
        System.out.println(bogies);

        // Sort using Comparator (by capacity)
        bogies.sort(Comparator.comparingInt(b -> b.capacity));

        // Display after sorting
        System.out.println("\nAfter Sorting by Capacity (Ascending):");
        System.out.println(bogies);

        // ================= END =================
        System.out.println("\nSystem ready for further operations...");
    }
}