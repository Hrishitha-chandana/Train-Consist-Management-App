import java.util.*;

/**
 * UC14: Custom Exception for Invalid Bogie Capacity
 */
public class TrainConsistManagementApp {

    // ================= CUSTOM EXCEPTION =================
    static class InvalidCapacityException extends Exception {
        public InvalidCapacityException(String message) {
            super(message);
        }
    }

    // ================= PASSENGER BOGIE =================
    static class PassengerBogie {
        String type;
        int capacity;

        // Constructor with validation
        PassengerBogie(String type, int capacity) throws InvalidCapacityException {

            if (capacity <= 0) {
                throw new InvalidCapacityException("Capacity must be greater than zero");
            }

            this.type = type;
            this.capacity = capacity;
        }

        @Override
        public String toString() {
            return type + " (Capacity: " + capacity + ")";
        }
    }

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println(" Train Consist Management App ");
        System.out.println("=====================================");

        // ================= UC14 =================

        List<PassengerBogie> bogies = new ArrayList<>();

        try {
            // Valid bogies
            bogies.add(new PassengerBogie("Sleeper", 72));
            bogies.add(new PassengerBogie("AC Chair", 54));

            // Invalid bogie (test case)
            bogies.add(new PassengerBogie("First Class", -10)); // ❌ throws exception

        } catch (InvalidCapacityException e) {
            System.out.println("\nError: " + e.getMessage());
        }

        // Display valid bogies only
        System.out.println("\nFinal Bogie List:");
        System.out.println(bogies);

        // ================= END =================
        System.out.println("\nSystem running safely...");
    }
}