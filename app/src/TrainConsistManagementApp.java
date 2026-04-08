import java.util.*;

/**
 * UC12: Safety Compliance Check for Goods Bogies
 */
public class TrainConsistManagementApp {

    // Goods Bogie class
    static class GoodsBogie {
        String type;
        String cargo;

        GoodsBogie(String type, String cargo) {
            this.type = type;
            this.cargo = cargo;
        }

        @Override
        public String toString() {
            return type + " (" + cargo + ")";
        }
    }

    public static void main(String[] args) {

        // Welcome Message
        System.out.println("=====================================");
        System.out.println(" Train Consist Management App ");
        System.out.println("=====================================");

        // ================= UC12 =================

        // Create list of goods bogies
        List<GoodsBogie> goodsBogies = new ArrayList<>();

        goodsBogies.add(new GoodsBogie("Cylindrical", "Petroleum")); // valid
        goodsBogies.add(new GoodsBogie("Open", "Coal"));             // valid
        goodsBogies.add(new GoodsBogie("Box", "Grain"));             // valid

        // Uncomment below line to test invalid case
        // goodsBogies.add(new GoodsBogie("Cylindrical", "Coal"));   // INVALID

        System.out.println("\nGoods Bogies:");
        System.out.println(goodsBogies);

        // Safety validation using allMatch()
        boolean isSafe = goodsBogies.stream()
                .allMatch(b ->
                        // Rule:
                        // If Cylindrical → must carry Petroleum
                        !b.type.equals("Cylindrical") || b.cargo.equals("Petroleum")
                );

        // Display result
        System.out.println("\nSafety Compliance Status: " +
                (isSafe ? "SAFE ✅" : "UNSAFE ❌"));

        // ================= END =================
        System.out.println("\nSystem ready for further operations...");
    }
}