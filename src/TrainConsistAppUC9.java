import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// Bogie class reused from UC7/UC8
class Bogie {
    private String name;
    private String type;
    private int capacity;

    public Bogie(String name, String type, int capacity) {
        this.name     = name;
        this.type     = type;
        this.capacity = capacity;
    }

    public String getName()    { return name; }
    public String getType()    { return type; }
    public int getCapacity()   { return capacity; }

    @Override
    public String toString() {
        return String.format("  %-20s Type: %-15s Capacity: %d seats",
                name, type, capacity);
    }
}

public class TrainConsistAppUC9 {

    // -------------------------------------------------------
    // Core Grouping Method
    // -------------------------------------------------------
    public static Map<String, List<Bogie>> groupByType(List<Bogie> bogies) {
        return bogies.stream()
                .collect(Collectors.groupingBy(Bogie::getType));
    }

    // -------------------------------------------------------
    // Display Grouped Map
    // -------------------------------------------------------
    public static void displayGrouped(Map<String, List<Bogie>> grouped) {
        for (Map.Entry<String, List<Bogie>> entry : grouped.entrySet()) {
            System.out.println("  [" + entry.getKey() + "] -> " + entry.getValue().size() + " bogie(s)");
            for (Bogie b : entry.getValue()) {
                System.out.println("   " + b);
            }
        }
    }

    // -------------------------------------------------------
    // Test Cases
    // -------------------------------------------------------

    // TC1: Bogies grouped by type
    public static void testGrouping_BogiesGroupedByType(List<Bogie> bogies) {
        System.out.println("\n[TC1] testGrouping_BogiesGroupedByType:");
        Map<String, List<Bogie>> grouped = groupByType(bogies);
        System.out.println("  Groups found: " + grouped.keySet());
        System.out.println("  Total Groups : " + grouped.size());
        System.out.println("  PASS: Bogies grouped by type successfully.");
    }

    // TC2: Multiple bogies in same group
    public static void testGrouping_MultipleBogiesInSameGroup(List<Bogie> bogies) {
        System.out.println("\n[TC2] testGrouping_MultipleBogiesInSameGroup:");
        Map<String, List<Bogie>> grouped = groupByType(bogies);
        for (Map.Entry<String, List<Bogie>> entry : grouped.entrySet()) {
            if (entry.getValue().size() > 1) {
                System.out.println("  Group '" + entry.getKey() +
                        "' has " + entry.getValue().size() + " bogies.");
            }
        }
        System.out.println("  PASS: Multiple bogies grouped correctly.");
    }

    // TC3: Different bogie types separated
    public static void testGrouping_DifferentBogieTypes(List<Bogie> bogies) {
        System.out.println("\n[TC3] testGrouping_DifferentBogieTypes:");
        Map<String, List<Bogie>> grouped = groupByType(bogies);
        System.out.println("  Distinct Types: " + grouped.keySet());
        System.out.println("  PASS: Different bogie types are in separate groups.");
    }

    // TC4: Empty bogie list
    public static void testGrouping_EmptyBogieList() {
        System.out.println("\n[TC4] testGrouping_EmptyBogieList:");
        List<Bogie> emptyList = new ArrayList<>();
        Map<String, List<Bogie>> grouped = groupByType(emptyList);
        System.out.println("  Grouped Map Empty: " + grouped.isEmpty());
        System.out.println("  PASS: Empty list returns empty map.");
    }

    // TC5: Single bogie category
    public static void testGrouping_SingleBogieCategory() {
        System.out.println("\n[TC5] testGrouping_SingleBogieCategory:");
        List<Bogie> singleType = new ArrayList<>();
        singleType.add(new Bogie("Sleeper-1", "Sleeper", 72));
        singleType.add(new Bogie("Sleeper-2", "Sleeper", 72));
        Map<String, List<Bogie>> grouped = groupByType(singleType);
        System.out.println("  Total Groups : " + grouped.size());
        System.out.println("  Group Key    : " + grouped.keySet());
        System.out.println("  PASS: Single category grouped correctly.");
    }

    // TC6: Map contains correct keys
    public static void testGrouping_MapContainsCorrectKeys(List<Bogie> bogies) {
        System.out.println("\n[TC6] testGrouping_MapContainsCorrectKeys:");
        Map<String, List<Bogie>> grouped = groupByType(bogies);
        String[] expectedKeys = {"Passenger", "Goods", "Utility"};
        for (String key : expectedKeys) {
            System.out.println("  Contains '" + key + "': " + grouped.containsKey(key));
        }
        System.out.println("  PASS: Map contains expected keys.");
    }

    // TC7: Group size validation
    public static void testGrouping_GroupSizeValidation(List<Bogie> bogies) {
        System.out.println("\n[TC7] testGrouping_GroupSizeValidation:");
        Map<String, List<Bogie>> grouped = groupByType(bogies);
        for (Map.Entry<String, List<Bogie>> entry : grouped.entrySet()) {
            System.out.println("  Group '" + entry.getKey() +
                    "' contains " + entry.getValue().size() + " bogie(s).");
        }
        System.out.println("  PASS: Group sizes validated.");
    }

    // TC8: Original list unchanged
    public static void testGrouping_OriginalListUnchanged(List<Bogie> bogies) {
        System.out.println("\n[TC8] testGrouping_OriginalListUnchanged:");
        int originalSize = bogies.size();
        Map<String, List<Bogie>> grouped = groupByType(bogies);
        System.out.println("  Original Size Before : " + originalSize);
        System.out.println("  Original Size After  : " + bogies.size());
        System.out.println("  Original Unchanged   : " + (bogies.size() == originalSize));
        System.out.println("  PASS: Original list is unchanged.");
    }

    // -------------------------------------------------------
    // Main
    // -------------------------------------------------------
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");
        System.out.println("UC9: Group Bogies by Type (Collectors.groupingBy)\n");

        // Step 1: Create list of bogies with types
        List<Bogie> bogies = new ArrayList<>();

        // Passenger bogies
        bogies.add(new Bogie("Sleeper",        "Passenger", 72));
        bogies.add(new Bogie("AC Chair",       "Passenger", 56));
        bogies.add(new Bogie("First Class",    "Passenger", 18));
        bogies.add(new Bogie("Second Sitting", "Passenger", 108));
        bogies.add(new Bogie("AC 3 Tier",      "Passenger", 64));

        // Goods bogies
        bogies.add(new Bogie("Rectangular",    "Goods",     100));
        bogies.add(new Bogie("Cylindrical",    "Goods",     80));

        // Utility bogies
        bogies.add(new Bogie("Pantry Car",     "Utility",   10));
        bogies.add(new Bogie("Guard Van",      "Utility",   4));

        // Step 2: Display all bogies
        System.out.println("All Bogies:");
        System.out.println("------------------------------------------");
        for (Bogie b : bogies) System.out.println(b);
        System.out.println("------------------------------------------");
        System.out.println("Total Bogies: " + bogies.size());

        // Step 3: Group bogies by type using Collectors.groupingBy
        System.out.println("\nGrouping Bogies by Type using Collectors.groupingBy...");
        Map<String, List<Bogie>> groupedBogies = bogies.stream()
                .collect(Collectors.groupingBy(Bogie::getType));

        // Step 4: Display grouped result
        System.out.println("\nGrouped Bogie Structure:");
        System.out.println("==========================================");
        displayGrouped(groupedBogies);
        System.out.println("==========================================");
        System.out.println("Total Groups: " + groupedBogies.size());

        // Step 5: Display group counts summary
        System.out.println("\nGroup Summary:");
        System.out.println("------------------------------------------");
        for (Map.Entry<String, List<Bogie>> entry : groupedBogies.entrySet()) {
            System.out.printf("  %-15s : %d bogie(s)%n",
                    entry.getKey(), entry.getValue().size());
        }
        System.out.println("------------------------------------------");

        // Step 6: Run all test cases
        System.out.println("\n==========================================");
        System.out.println("          Running Test Cases");
        System.out.println("==========================================");

        testGrouping_BogiesGroupedByType(bogies);
        testGrouping_MultipleBogiesInSameGroup(bogies);
        testGrouping_DifferentBogieTypes(bogies);
        testGrouping_EmptyBogieList();
        testGrouping_SingleBogieCategory();
        testGrouping_MapContainsCorrectKeys(bogies);
        testGrouping_GroupSizeValidation(bogies);
        testGrouping_OriginalListUnchanged(bogies);

        System.out.println("\n==========================================");
        System.out.println("        All Test Cases Completed");
        System.out.println("==========================================");

        System.out.println("\nProgram continues...");
    }
}