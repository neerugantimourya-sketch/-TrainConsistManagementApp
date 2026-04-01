import java.util.HashSet;
import java.util.Set;

public class TrainConsistAppUC3 {
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");
        System.out.println("UC3: Track Unique Bogie IDs (HashSet)\n");

        // Step 1: Create HashSet for bogie IDs
        Set<String> bogieIds = new HashSet<>();

        // Step 2: Add bogie IDs (including duplicates intentionally)
        System.out.println("Adding Bogie IDs...");
        System.out.println("  Adding BG101 -> " + (bogieIds.add("BG101") ? "Added" : "Duplicate - Ignored"));
        System.out.println("  Adding BG102 -> " + (bogieIds.add("BG102") ? "Added" : "Duplicate - Ignored"));
        System.out.println("  Adding BG103 -> " + (bogieIds.add("BG103") ? "Added" : "Duplicate - Ignored"));
        System.out.println("  Adding BG101 -> " + (bogieIds.add("BG101") ? "Added" : "Duplicate - Ignored"));
        System.out.println("  Adding BG104 -> " + (bogieIds.add("BG104") ? "Added" : "Duplicate - Ignored"));
        System.out.println("  Adding BG102 -> " + (bogieIds.add("BG102") ? "Added" : "Duplicate - Ignored"));
        System.out.println("  Adding BG105 -> " + (bogieIds.add("BG105") ? "Added" : "Duplicate - Ignored"));

        // Step 3: Display unique bogie IDs
        System.out.println("\nUnique Bogie IDs in Train:");
        for (String id : bogieIds) {
            System.out.println("  - " + id);
        }

        // Step 4: Display total unique count
        System.out.println("\nTotal Unique Bogie IDs: " + bogieIds.size());

        // Step 5: Check existence
        System.out.println("\nChecking Bogie ID Existence:");
        System.out.println("  Contains 'BG101': " + bogieIds.contains("BG101"));
        System.out.println("  Contains 'BG999': " + bogieIds.contains("BG999"));

        System.out.println("\nNote: Duplicates are automatically ignored by HashSet.");
        System.out.println("\nProgram continues...");
    }
}