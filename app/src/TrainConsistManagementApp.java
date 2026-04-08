import java.util.ArrayList;
import java.util.List;

/**
 * UC2: Add Passenger Bogies to Train (ArrayList Operations)
 */
public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // Welcome Message
        System.out.println("=====================================");
        System.out.println(" Train Consist Management App ");
        System.out.println("=====================================");

        // Initialize train consist
        List<String> trainConsist = new ArrayList<>();
        System.out.println("Train consist initialized.");
        System.out.println("Initial number of bogies: " + trainConsist.size());

        // ================= UC2 START =================

        // Add passenger bogies
        trainConsist.add("Sleeper");
        trainConsist.add("AC Chair");
        trainConsist.add("First Class");

        // Display bogies after insertion
        System.out.println("\nBogies after adding:");
        System.out.println(trainConsist);

        // Remove a bogie (AC Chair)
        trainConsist.remove("AC Chair");

        // Display after removal
        System.out.println("\nBogies after removing AC Chair:");
        System.out.println(trainConsist);

        // Check if Sleeper exists
        boolean exists = trainConsist.contains("Sleeper");
        System.out.println("\nDoes Sleeper bogie exist? " + exists);

        // Final state
        System.out.println("\nFinal train consist:");
        System.out.println(trainConsist);

        // ================= UC2 END =================

        System.out.println("\nSystem ready for further operations...");
    }
}