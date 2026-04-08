import java.util.*;

/**
 * UC15: Safe Cargo Assignment using try-catch-finally
 */
public class TrainConsistManagementApp {

    // ================= CUSTOM RUNTIME EXCEPTION =================
    static class CargoSafetyException extends RuntimeException {
        public CargoSafetyException(String message) {
            super(message);
        }
    }

    // ================= GOODS BOGIE =================
    static class GoodsBogie {
        String type;
        String cargo;

        GoodsBogie(String type) {
            this.type = type;
        }

        // Method to assign cargo safely
        public void assignCargo(String cargo) {

            try {
                // Rule:
                // Rectangular bogie cannot carry Petroleum
                if (type.equals("Rectangular") && cargo.equals("Petroleum")) {
                    throw new CargoSafetyException("Unsafe: Rectangular bogie cannot carry Petroleum");
                }

                // If safe → assign cargo
                this.cargo = cargo;
                System.out.println("Cargo assigned successfully: " + type + " -> " + cargo);

            } catch (CargoSafetyException e) {
                System.out.println("Error: " + e.getMessage());

            } finally {
                System.out.println("Assignment attempt completed for " + type);
            }
        }

        @Override
        public String toString() {
            return type + " (" + (cargo != null ? cargo : "No Cargo") + ")";
        }
    }

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println(" Train Consist Management App ");
        System.out.println("=====================================");

        // ================= UC15 =================

        // Create bogies
        GoodsBogie b1 = new GoodsBogie("Cylindrical");
        GoodsBogie b2 = new GoodsBogie("Rectangular");

        // Safe assignment
        b1.assignCargo("Petroleum");

        System.out.println();

        // Unsafe assignment
        b2.assignCargo("Petroleum");

        System.out.println();

        // Program continues normally
        System.out.println("Final Bogie States:");
        System.out.println(b1);
        System.out.println(b2);

        // ================= END =================
        System.out.println("\nSystem running safely...");
    }
}