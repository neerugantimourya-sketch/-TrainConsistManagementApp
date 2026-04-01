import java.util.*;
import java.util.stream.Collectors;

// -------------------------------------------------------
// Bogie Class
// -------------------------------------------------------
class Bogie {
    private String name;
    private int capacity;

    public Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    public String getName() { return name; }
    public int getCapacity() { return capacity; }

    @Override
    public String toString() {
        return name + " (" + capacity + " seats)";
    }
}

// -------------------------------------------------------
// Main Application
// -------------------------------------------------------
public class TrainConsistAppUC13 {

    // -------------------------------------------------------
    // Loop-Based Filtering
    // -------------------------------------------------------
    public static List<Bogie> filterWithLoop(List<Bogie> bogies) {
        List<Bogie> result = new ArrayList<>();
        for (Bogie b : bogies) {
            if (b.getCapacity() > 60) {
                result.add(b);
            }
        }
        return result;
    }

    // -------------------------------------------------------
    // Stream-Based Filtering
    // -------------------------------------------------------
    public static List<Bogie> filterWithStream(List<Bogie> bogies) {
        return bogies.stream()
                .filter(b -> b.getCapacity() > 60)
                .collect(Collectors.toList());
    }

    // -------------------------------------------------------
    // Performance Measurement
    // -------------------------------------------------------
    public static void comparePerformance(List<Bogie> bogies) {

        // Loop Timing
        long startLoop = System.nanoTime();
        List<Bogie> loopResult = filterWithLoop(bogies);
        long endLoop = System.nanoTime();
        long loopTime = endLoop - startLoop;

        // Stream Timing
        long startStream = System.nanoTime();
        List<Bogie> streamResult = filterWithStream(bogies);
        long endStream = System.nanoTime();
        long streamTime = endStream - startStream;

        // Results
        System.out.println("\n==========================================");
        System.out.println("Performance Comparison");
        System.out.println("==========================================");

        System.out.println("Loop Result Size   : " + loopResult.size());
        System.out.println("Stream Result Size : " + streamResult.size());

        System.out.println("Loop Time   : " + loopTime + " ns");
        System.out.println("Stream Time : " + streamTime + " ns");

        System.out.println("==========================================");
    }

    // -------------------------------------------------------
    // Test Cases
    // -------------------------------------------------------
    public static void testLoopFilteringLogic(List<Bogie> bogies) {
        System.out.println("\n[TC1] Loop Filtering:");
        List<Bogie> result = filterWithLoop(bogies);
        System.out.println("  Filtered Count: " + result.size());
    }

    public static void testStreamFilteringLogic(List<Bogie> bogies) {
        System.out.println("\n[TC2] Stream Filtering:");
        List<Bogie> result = filterWithStream(bogies);
        System.out.println("  Filtered Count: " + result.size());
    }

    public static void testLoopAndStreamResultsMatch(List<Bogie> bogies) {
        System.out.println("\n[TC3] Result Match:");
        int loopSize = filterWithLoop(bogies).size();
        int streamSize = filterWithStream(bogies).size();
        System.out.println("  Loop Size   : " + loopSize);
        System.out.println("  Stream Size : " + streamSize);
        System.out.println("  Match       : " + (loopSize == streamSize));
    }

    public static void testExecutionTimeMeasurement(List<Bogie> bogies) {
        System.out.println("\n[TC4] Execution Time:");
        long start = System.nanoTime();
        filterWithLoop(bogies);
        long end = System.nanoTime();
        System.out.println("  Time > 0 : " + ((end - start) > 0));
    }

    public static void testLargeDatasetProcessing() {
        System.out.println("\n[TC5] Large Dataset:");

        List<Bogie> largeList = new ArrayList<>();
        for (int i = 0; i < 100000; i++) {
            largeList.add(new Bogie("Bogie-" + i, i % 120));
        }

        comparePerformance(largeList);
        System.out.println("  PASS: Large dataset processed.");
    }

    // -------------------------------------------------------
    // MAIN METHOD
    // -------------------------------------------------------
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");
        System.out.println("UC13: Performance Comparison (Loops vs Streams)\n");

        // Step 1: Create Bogies
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 56));
        bogies.add(new Bogie("First Class", 18));
        bogies.add(new Bogie("Second Sitting", 108));
        bogies.add(new Bogie("AC 3 Tier", 64));

        // Step 2: Compare Performance
        comparePerformance(bogies);

        // Step 3: Run Test Cases
        System.out.println("\n==========================================");
        System.out.println("Running Performance Test Cases");
        System.out.println("==========================================");

        testLoopFilteringLogic(bogies);
        testStreamFilteringLogic(bogies);
        testLoopAndStreamResultsMatch(bogies);
        testExecutionTimeMeasurement(bogies);
        testLargeDatasetProcessing();

        System.out.println("\n==========================================");
        System.out.println("All Tests Completed");
        System.out.println("==========================================");

        System.out.println("\nProgram continues...");
    }
}