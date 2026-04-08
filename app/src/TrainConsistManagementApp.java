import java.util.Arrays;

/**
 * UC16: Bubble Sort for Passenger Bogie Capacities
 */
public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println(" Train Consist Management App ");
        System.out.println("=====================================");

        // ================= UC16 =================

        // Unsorted capacities
        int[] capacities = {72, 56, 24, 70, 60};

        System.out.println("\nOriginal Capacities:");
        System.out.println(Arrays.toString(capacities));

        // Bubble Sort
        int n = capacities.length;

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                // Compare adjacent elements
                if (capacities[j] > capacities[j + 1]) {

                    // Swap
                    int temp = capacities[j];
                    capacities[j] = capacities[j + 1];
                    capacities[j + 1] = temp;
                }
            }
        }

        // Display sorted array
        System.out.println("\nSorted Capacities (Ascending):");
        System.out.println(Arrays.toString(capacities));

        // ================= END =================
        System.out.println("\nSystem ready for further operations...");
    }
}