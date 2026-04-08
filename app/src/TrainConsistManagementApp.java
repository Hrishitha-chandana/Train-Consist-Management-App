import java.util.Arrays;

/**
 * UC18: Linear Search for Bogie ID
 */
public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println(" Train Consist Management App ");
        System.out.println("=====================================");

        // ================= UC18 =================

        // Array of bogie IDs (unsorted)
        String[] bogieIDs = {"BG101", "BG205", "BG309", "BG412", "BG550"};

        // Search key
        String searchKey = "BG309";

        System.out.println("\nBogie List:");
        System.out.println(Arrays.toString(bogieIDs));

        System.out.println("\nSearching for Bogie ID: " + searchKey);

        // Linear Search
        boolean found = false;

        for (int i = 0; i < bogieIDs.length; i++) {

            if (bogieIDs[i].equals(searchKey)) {
                found = true;
                System.out.println("Bogie found at position: " + i);
                break; // Early termination
            }
        }

        if (!found) {
            System.out.println("Bogie not found in the train consist.");
        }

        // ================= END =================
        System.out.println("\nSystem ready for further operations...");
    }
}