import java.util.HashMap;
import java.util.Map;

public class TrainConsistAppUC6 {
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");
        System.out.println("UC6: Map Bogie to Capacity (HashMap)\n");

        // Step 1: Create HashMap to store bogie-capacity mapping
        Map<String, Integer> bogieCapacity = new HashMap<>();

        // Step 2: Insert bogie-capacity pairs using put()
        System.out.println("Mapping Bogies to Capacities...");
        bogieCapacity.put("Sleeper",     72);
        bogieCapacity.put("AC Chair",    64);
        bogieCapacity.put("First Class", 18);
        bogieCapacity.put("Pantry Car",  10);
        bogieCapacity.put("Cargo",      100);
        bogieCapacity.put("Guard",        4);

        System.out.println("Bogie-Capacity mapping created successfully.\n");

        // Step 3: Display all bogie-capacity pairs using entrySet()
        System.out.println("Bogie Capacity Details:");
        System.out.println("------------------------------------------");
        System.out.printf("  %-20s %s%n", "Bogie Name", "Capacity");
        System.out.println("------------------------------------------");
        for (Map.Entry<String, Integer> entry : bogieCapacity.entrySet()) {
            System.out.printf("  %-20s %d seats/units%n",
                    entry.getKey(), entry.getValue());
        }
        System.out.println("------------------------------------------");

        // Step 4: Fast lookup using key
        System.out.println("\nFast Lookup Using Bogie Name:");
        System.out.println("  Capacity of 'Sleeper'     : " + bogieCapacity.get("Sleeper")     + " seats");
        System.out.println("  Capacity of 'AC Chair'    : " + bogieCapacity.get("AC Chair")    + " seats");
        System.out.println("  Capacity of 'First Class' : " + bogieCapacity.get("First Class") + " seats");
        System.out.println("  Capacity of 'Cargo'       : " + bogieCapacity.get("Cargo")       + " units");

        // Step 5: Update a capacity value
        System.out.println("\nUpdating 'Sleeper' capacity from 72 to 80...");
        bogieCapacity.put("Sleeper", 80);
        System.out.println("  Updated Capacity of 'Sleeper': " + bogieCapacity.get("Sleeper") + " seats");

        // Step 6: Check if a bogie exists in map
        System.out.println("\nChecking Bogie Existence in Map:");
        System.out.println("  Contains 'AC Chair'    : " + bogieCapacity.containsKey("AC Chair"));
        System.out.println("  Contains 'Economy'     : " + bogieCapacity.containsKey("Economy"));

        // Step 7: Calculate total capacity
        int totalCapacity = 0;
        for (int capacity : bogieCapacity.values()) {
            totalCapacity += capacity;
        }
        System.out.println("\nTotal Train Capacity : " + totalCapacity + " seats/units");
        System.out.println("Total Bogies Mapped  : " + bogieCapacity.size());

        System.out.println("\nProgram continues...");
    }
}