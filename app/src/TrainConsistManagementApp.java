import java.util.Arrays;

/**
 * UC20: Exception Handling During Search Operations
 */
public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println(" Train Consist Management App ");
        System.out.println("=====================================");

        // ================= UC20 =================

        // Case 1: Empty bogie list (to test exception)
        String[] bogieIDs = {};

        // Case 2: Uncomment to test normal behavior
        // String[] bogieIDs = {"BG101", "BG205", "BG309"};

        String searchKey = "BG101";

        try {

            // 🔴 Fail-Fast Check
            if (bogieIDs.length == 0) {
                throw new IllegalStateException("Cannot perform search: Train has no bogies.");
            }

            // Proceed with search (Linear Search here)
            boolean found = false;

            for (String id : bogieIDs) {
                if (id.equals(searchKey)) {
                    found = true;
                    break;
                }
            }

            // Result display
            if (found) {
                System.out.println("Bogie found: " + searchKey);
            } else {
                System.out.println("Bogie not found: " + searchKey);
            }

        } catch (IllegalStateException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        // ================= END =================
        System.out.println("\nSystem ready for further operations...");
    }
}