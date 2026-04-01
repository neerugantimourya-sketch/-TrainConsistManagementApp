import java.util.ArrayList;
import java.util.List;

public class TrainConsistAppUC2 {
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");
        System.out.println("UC2: Add Passenger Bogies to Train\n");

        // Step 1: Create ArrayList for passenger bogies
        List<String> bogies = new ArrayList<>();

        // Step 2: Add passenger bogies
        bogies.add("Sleeper");
        bogies.add("AC Chair");
        bogies.add("First Class");

        // Step 3: Display bogies after insertion
        System.out.println("Bogies after addition:");
        for (String bogie : bogies) {
            System.out.println("  - " + bogie);
        }
        System.out.println("Total Bogies: " + bogies.size());

        // Step 4: Remove a bogie
        bogies.remove("AC Chair");
        System.out.println("\nAfter removing 'AC Chair':");
        for (String bogie : bogies) {
            System.out.println("  - " + bogie);
        }
        System.out.println("Total Bogies: " + bogies.size());

        // Step 5: Check if a bogie exists
        System.out.println("\nChecking existence:");
        System.out.println("  Contains 'Sleeper'    : " + bogies.contains("Sleeper"));
        System.out.println("  Contains 'AC Chair'   : " + bogies.contains("AC Chair"));
        System.out.println("  Contains 'First Class': " + bogies.contains("First Class"));

        // Step 6: Final list state
        System.out.println("\nFinal Bogie List:");
        for (String bogie : bogies) {
            System.out.println("  - " + bogie);
        }
        System.out.println("Total Bogies: " + bogies.size());

        System.out.println("\nProgram continues...");
    }
}