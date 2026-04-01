import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

// Bogie class reused from UC7
class Bogie {
    private String name;
    private int capacity;

    public Bogie(String name, int capacity) {
        this.name     = name;
        this.capacity = capacity;
    }

    public String getName()  { return name; }
    public int getCapacity() { return capacity; }

    @Override
    public String toString() {
        return String.format("  %-20s Capacity: %d seats", name, capacity);
    }
}

public class TrainConsistAppUC8 {

    // -------------------------------------------------------
    // Core Filter Method
    // -------------------------------------------------------
    public static List<Bogie> filterByCapacity(List<Bogie> bogies, int threshold) {
        return bogies.stream()
                .filter(b -> b.getCapacity() > threshold)
                .collect(Collectors.toList());
    }

    // -------------------------------------------------------
    // Test Cases
    // -------------------------------------------------------

    // TC1: Bogies with capacity > 70
    public static void testFilter_CapacityGreaterThanThreshold(List<Bogie> bogies) {
        System.out.println("\n[TC1] testFilter_CapacityGreaterThanThreshold (threshold = 70):");
        List<Bogie> result = filterByCapacity(bogies, 70);
        if (result.isEmpty()) {
            System.out.println("  No bogies found.");
        } else {
            for (Bogie b : result) System.out.println(b);
        }
        System.out.println("  Result Count: " + result.size());
    }

    // TC2: Bogies with capacity == 70 should NOT appear (filter is >)
    public static void testFilter_CapacityEqualToThreshold(List<Bogie> bogies) {
        System.out.println("\n[TC2] testFilter_CapacityEqualToThreshold (threshold = 72):");
        List<Bogie> result = filterByCapacity(bogies, 72);
        boolean found = result.stream().anyMatch(b -> b.getCapacity() == 72);
        System.out.println("  Bogies with capacity == 72 included: " + found);
        System.out.println("  Result Count: " + result.size());
    }

    // TC3: Bogies with capacity < 70 should be excluded
    public static void testFilter_CapacityLessThanThreshold(List<Bogie> bogies) {
        System.out.println("\n[TC3] testFilter_CapacityLessThanThreshold (threshold = 70):");
        List<Bogie> result = filterByCapacity(bogies, 70);
        boolean hasLow = result.stream().anyMatch(b -> b.getCapacity() < 70);
        System.out.println("  Bogies with capacity < 70 included: " + hasLow);
        for (Bogie b : result) System.out.println(b);
    }

    // TC4: Multiple bogies matching
    public static void testFilter_MultipleBogiesMatching(List<Bogie> bogies) {
        System.out.println("\n[TC4] testFilter_MultipleBogiesMatching (threshold = 50):");
        List<Bogie> result = filterByCapacity(bogies, 50);
        System.out.println("  All bogies with capacity > 50:");
        for (Bogie b : result) System.out.println(b);
        System.out.println("  Result Count: " + result.size());
    }

    // TC5: No bogies matching
    public static void testFilter_NoBogiesMatching(List<Bogie> bogies) {
        System.out.println("\n[TC5] testFilter_NoBogiesMatching (threshold = 200):");
        List<Bogie> result = filterByCapacity(bogies, 200);
        System.out.println("  Filtered list empty: " + result.isEmpty());
        System.out.println("  Result Count: " + result.size());
    }

    // TC6: All bogies matching
    public static void testFilter_AllBogiesMatching(List<Bogie> bogies) {
        System.out.println("\n[TC6] testFilter_AllBogiesMatching (threshold = 0):");
        List<Bogie> result = filterByCapacity(bogies, 0);
        System.out.println("  All bogies returned: " + (result.size() == bogies.size()));
        System.out.println("  Result Count: " + result.size());
    }

    // TC7: Empty bogie list
    public static void testFilter_EmptyBogieList() {
        System.out.println("\n[TC7] testFilter_EmptyBogieList:");
        List<Bogie> emptyList = new ArrayList<>();
        List<Bogie> result    = filterByCapacity(emptyList, 50);
        System.out.println("  Filtered list empty: " + result.isEmpty());
        System.out.println("  Result Count: " + result.size());
    }

    // TC8: Original list unchanged
    public static void testFilter_OriginalListUnchanged(List<Bogie> bogies) {
        System.out.println("\n[TC8] testFilter_OriginalListUnchanged:");
        int originalSize = bogies.size();
        List<Bogie> result = filterByCapacity(bogies, 60);
        System.out.println("  Original Size Before : " + originalSize);
        System.out.println("  Original Size After  : " + bogies.size());
        System.out.println("  Original Unchanged   : " + (bogies.size() == originalSize));
    }

    // -------------------------------------------------------
    // Main
    // -------------------------------------------------------
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");
        System.out.println("UC8: Filter Passenger Bogies Using Streams\n");

        // Step 1: Create list of bogies
        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper",        72));
        bogies.add(new Bogie("AC Chair",       56));
        bogies.add(new Bogie("First Class",    18));
        bogies.add(new Bogie("Second Sitting", 108));
        bogies.add(new Bogie("AC 3 Tier",      64));
        bogies.add(new Bogie("AC 2 Tier",      46));
        bogies.add(new Bogie("Pantry Car",     10));

        // Step 2: Display all bogies
        System.out.println("All Bogies:");
        System.out.println("------------------------------------------");
        for (Bogie b : bogies) System.out.println(b);
        System.out.println("------------------------------------------");
        System.out.println("Total Bogies: " + bogies.size());

        // Step 3: Filter bogies with capacity > 60
        System.out.println("\nFiltering Bogies with Capacity > 60 using Stream API:");
        System.out.println("------------------------------------------");
        List<Bogie> filtered = bogies.stream()
                .filter(b -> b.getCapacity() > 60)
                .collect(Collectors.toList());

        for (Bogie b : filtered) System.out.println(b);
        System.out.println("------------------------------------------");
        System.out.println("Filtered Bogies Count: " + filtered.size());

        // Step 4: Sort filtered bogies by capacity descending
        System.out.println("\nFiltered Bogies Sorted by Capacity (Descending):");
        System.out.println("------------------------------------------");
        filtered.stream()
                .sorted(Comparator.comparingInt(Bogie::getCapacity).reversed())
                .forEach(System.out::println);
        System.out.println("------------------------------------------");

        // Step 5: Run all test cases
        System.out.println("\n==========================================");
        System.out.println("          Running Test Cases");
        System.out.println("==========================================");

        testFilter_CapacityGreaterThanThreshold(bogies);
        testFilter_CapacityEqualToThreshold(bogies);
        testFilter_CapacityLessThanThreshold(bogies);
        testFilter_MultipleBogiesMatching(bogies);
        testFilter_NoBogiesMatching(bogies);
        testFilter_AllBogiesMatching(bogies);
        testFilter_EmptyBogieList();
        testFilter_OriginalListUnchanged(bogies);

        System.out.println("\n==========================================");
        System.out.println("        All Test Cases Completed");
        System.out.println("==========================================");

        System.out.println("\nProgram continues...");
    }
}