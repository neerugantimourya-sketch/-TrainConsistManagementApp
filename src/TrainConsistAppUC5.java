import java.util.LinkedHashSet;
import java.util.Set;

public class TrainConsistAppUC5 {
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");
        System.out.println("UC5: Preserve Insertion Order of Bogies (LinkedHashSet)\n");

        // Step 1: Create LinkedHashSet for train formation
        Set<String> trainFormation = new LinkedHashSet<>();

        // Step 2: Add bogies in order
        System.out.println("Attaching Bogies to Train Formation...");
        System.out.println("  Attaching 'Engine'      -> " + (trainFormation.add("Engine")      ? "Attached" : "Duplicate - Ignored"));
        System.out.println("  Attaching 'Sleeper'     -> " + (trainFormation.add("Sleeper")     ? "Attached" : "Duplicate - Ignored"));
        System.out.println("  Attaching 'AC Chair'    -> " + (trainFormation.add("AC Chair")    ? "Attached" : "Duplicate - Ignored"));
        System.out.println("  Attaching 'Pantry Car'  -> " + (trainFormation.add("Pantry Car")  ? "Attached" : "Duplicate - Ignored"));
        System.out.println("  Attaching 'Cargo'       -> " + (trainFormation.add("Cargo")       ? "Attached" : "Duplicate - Ignored"));
        System.out.println("  Attaching 'Guard'       -> " + (trainFormation.add("Guard")       ? "Attached" : "Duplicate - Ignored"));

        // Step 3: Attempt duplicate insertions
        System.out.println("\nAttempting Duplicate Attachments...");
        System.out.println("  Attaching 'Sleeper'     -> " + (trainFormation.add("Sleeper")     ? "Attached" : "Duplicate - Ignored"));
        System.out.println("  Attaching 'Engine'      -> " + (trainFormation.add("Engine")      ? "Attached" : "Duplicate - Ignored"));
        System.out.println("  Attaching 'Cargo'       -> " + (trainFormation.add("Cargo")       ? "Attached" : "Duplicate - Ignored"));

        // Step 4: Display final formation in insertion order
        System.out.println("\nFinal Train Formation (Insertion Order Preserved):");
        int position = 1;
        for (String bogie : trainFormation) {
            System.out.println("  Position " + position + " : " + bogie);
            position++;
        }

        // Step 5: Display total bogie count
        System.out.println("\nTotal Bogies in Formation: " + trainFormation.size());

        // Step 6: Check existence
        System.out.println("\nChecking Bogie Existence:");
        System.out.println("  Contains 'Sleeper'    : " + trainFormation.contains("Sleeper"));
        System.out.println("  Contains 'First Class': " + trainFormation.contains("First Class"));
        System.out.println("  Contains 'Guard'      : " + trainFormation.contains("Guard"));

        System.out.println("\nNote: Insertion order is preserved and duplicates are ignored.");
        System.out.println("\nProgram continues...");
    }
}