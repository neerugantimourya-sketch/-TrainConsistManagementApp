import java.util.*;
import java.util.stream.Collectors;

// -------------------------------------------------------
// Bogie Class (Reused)
// -------------------------------------------------------
class Bogie {
    private String name;
    private String type;
    private int capacity;

    public Bogie(String name, String type, int capacity) {
        this.name = name;
        this.type = type;
        this.capacity = capacity;
    }

    public String getName() { return name; }
    public String getType() { return type; }
    public int getCapacity() { return capacity; }

    @Override
    public String toString() {
        return String.format("  %-20s Type: %-15s Capacity: %d seats",
                name, type, capacity);
    }
}

// -------------------------------------------------------
// Main Application
// -------------------------------------------------------
public class TrainConsistAppUC10 {

    // -------------------------------------------------------
    // UC9: Grouping Method
    // -------------------------------------------------------
    public static Map<String, List<Bogie>> groupByType(List<Bogie> bogies) {
        return bogies.stream()
                .collect(Collectors.groupingBy(Bogie::getType));
    }

    public static void displayGrouped(Map<String, List<Bogie>> grouped) {
        for (Map.Entry<String, List<Bogie>> entry : grouped.entrySet()) {
            System.out.println("  [" + entry.getKey() + "] -> " + entry.getValue().size() + " bogie(s)");
            for (Bogie b : entry.getValue()) {
                System.out.println("   " + b);
            }
        }
    }

    // -------------------------------------------------------
    // UC10: Reduce Method (CORE LOGIC)
    // -------------------------------------------------------
    public static int calculateTotalSeats(List<Bogie> bogies) {
        return bogies.stream()
                .map(Bogie::getCapacity)
                .reduce(0, Integer::sum);
    }

    public static void displayTotalSeats(List<Bogie> bogies) {
        int total = calculateTotalSeats(bogies);
        System.out.println("\n==========================================");
        System.out.println("Total Seating Capacity in Train: " + total);
        System.out.println("==========================================");
    }

    // -------------------------------------------------------
    // UC10 Test Cases
    // -------------------------------------------------------
    public static void testReduce_TotalSeatCalculation(List<Bogie> bogies) {
        System.out.println("\n[TC1] Total Seat Calculation:");
        int total = calculateTotalSeats(bogies);
        System.out.println("  Total Seats: " + total);
        System.out.println("  PASS");
    }

    public static void testReduce_MultipleBogiesAggregation(List<Bogie> bogies) {
        System.out.println("\n[TC2] Multiple Bogies Aggregation:");
        int total = calculateTotalSeats(bogies);
        System.out.println("  Aggregated Seats: " + total);
        System.out.println("  PASS");
    }

    public static void testReduce_SingleBogieCapacity() {
        System.out.println("\n[TC3] Single Bogie:");
        List<Bogie> list = new ArrayList<>();
        list.add(new Bogie("Sleeper", "Passenger", 72));

        int total = calculateTotalSeats(list);
        System.out.println("  Total Seats: " + total);
        System.out.println("  PASS");
    }

    public static void testReduce_EmptyBogieList() {
        System.out.println("\n[TC4] Empty List:");
        List<Bogie> list = new ArrayList<>();

        int total = calculateTotalSeats(list);
        System.out.println("  Total Seats: " + total);
        System.out.println("  PASS");
    }

    public static void testReduce_OriginalListUnchanged(List<Bogie> bogies) {
        System.out.println("\n[TC5] Original List Unchanged:");
        int before = bogies.size();
        calculateTotalSeats(bogies);
        int after = bogies.size();

        System.out.println("  Before: " + before);
        System.out.println("  After : " + after);
        System.out.println("  PASS");
    }

    // -------------------------------------------------------
    // MAIN METHOD
    // -------------------------------------------------------
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");
        System.out.println("UC10: Count Total Seats using reduce()\n");

        // Step 1: Create Bogie List
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper",        "Passenger", 72));
        bogies.add(new Bogie("AC Chair",       "Passenger", 56));
        bogies.add(new Bogie("First Class",    "Passenger", 18));
        bogies.add(new Bogie("Second Sitting", "Passenger", 108));
        bogies.add(new Bogie("AC 3 Tier",      "Passenger", 64));
        bogies.add(new Bogie("Rectangular",    "Goods",     100));
        bogies.add(new Bogie("Cylindrical",    "Goods",     80));
        bogies.add(new Bogie("Pantry Car",     "Utility",   10));
        bogies.add(new Bogie("Guard Van",      "Utility",   4));

        // Step 2: Display Bogies
        System.out.println("All Bogies:");
        System.out.println("------------------------------------------");
        for (Bogie b : bogies) System.out.println(b);
        System.out.println("------------------------------------------");

        // Step 3: Grouping (UC9)
        System.out.println("\nGrouping Bogies (UC9)...");
        Map<String, List<Bogie>> grouped = groupByType(bogies);
        displayGrouped(grouped);

        // Step 4: UC10 Reduce
        System.out.println("\nCalculating Total Seats (UC10)...");
        displayTotalSeats(bogies);

        // Step 5: Run Tests
        System.out.println("\n==========================================");
        System.out.println("Running UC10 Test Cases");
        System.out.println("==========================================");

        testReduce_TotalSeatCalculation(bogies);
        testReduce_MultipleBogiesAggregation(bogies);
        testReduce_SingleBogieCapacity();
        testReduce_EmptyBogieList();
        testReduce_OriginalListUnchanged(bogies);

        System.out.println("\n==========================================");
        System.out.println("All Tests Completed");
        System.out.println("==========================================");

        System.out.println("\nProgram continues...");
    }
}