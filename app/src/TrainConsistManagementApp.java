import java.util.Arrays;

/**
 * UC19: Binary Search for Bogie ID
 */
public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println(" Train Consist Management App ");
        System.out.println("=====================================");

        // ================= UC19 =================

        // Unsorted bogie IDs
        String[] bogieIDs = {"BG309", "BG101", "BG550", "BG205", "BG412"};

        // Search key
        String searchKey = "BG205";

        // Step 1: Sort the array (important!)
        Arrays.sort(bogieIDs);

        System.out.println("\nSorted Bogie IDs:");
        System.out.println(Arrays.toString(bogieIDs));

        System.out.println("\nSearching for Bogie ID: " + searchKey);

        // Binary Search
        int low = 0;
        int high = bogieIDs.length - 1;
        boolean found = false;

        while (low <= high) {

            int mid = (low + high) / 2;

            int result = bogieIDs[mid].compareTo(searchKey);

            if (result == 0) {
                found = true;
                System.out.println("Bogie found at position: " + mid);
                break;
            }
            else if (result < 0) {
                // mid value < search key → go right
                low = mid + 1;
            }
            else {
                // mid value > search key → go left
                high = mid - 1;
            }
        }

        if (!found) {
            System.out.println("Bogie not found in the train consist.");
        }

        // ================= END =================
        System.out.println("\nSystem ready for further operations...");
    }
}