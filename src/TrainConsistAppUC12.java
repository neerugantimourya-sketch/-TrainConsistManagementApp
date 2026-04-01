import java.util.*;

// -------------------------------------------------------
// Goods Bogie Class
// -------------------------------------------------------
class GoodsBogie {
    private String type;   // Cylindrical, Rectangular, Open, Box
    private String cargo;  // Petroleum, Coal, Grain

    public GoodsBogie(String type, String cargo) {
        this.type = type;
        this.cargo = cargo;
    }

    public String getType() { return type; }
    public String getCargo() { return cargo; }

    @Override
    public String toString() {
        return String.format("Type: %-15s Cargo: %s", type, cargo);
    }
}

// -------------------------------------------------------
// Main Application
// -------------------------------------------------------
public class TrainConsistAppUC12 {

    // -------------------------------------------------------
    // Safety Validation Logic (CORE)
    // -------------------------------------------------------
    public static boolean isTrainSafe(List<GoodsBogie> bogies) {
        return bogies.stream()
                .allMatch(b ->
                        !b.getType().equalsIgnoreCase("Cylindrical") ||
                                b.getCargo().equalsIgnoreCase("Petroleum")
                );
    }

    // -------------------------------------------------------
    // Display Result
    // -------------------------------------------------------
    public static void displaySafety(List<GoodsBogie> bogies) {
        System.out.println("\nGoods Bogies:");
        System.out.println("----------------------------------");
        for (GoodsBogie b : bogies) {
            System.out.println(b);
        }

        boolean safe = isTrainSafe(bogies);

        System.out.println("----------------------------------");
        System.out.println("Safety Status: " + (safe ? "SAFE ✅" : "UNSAFE ❌"));
        System.out.println("----------------------------------");
    }

    // -------------------------------------------------------
    // Test Cases
    // -------------------------------------------------------

    // TC1: All valid
    public static void testSafety_AllBogiesValid() {
        System.out.println("\n[TC1] All Bogies Valid:");
        List<GoodsBogie> list = Arrays.asList(
                new GoodsBogie("Cylindrical", "Petroleum"),
                new GoodsBogie("Open", "Coal")
        );
        System.out.println("  Result: " + isTrainSafe(list));
    }

    // TC2: Cylindrical invalid cargo
    public static void testSafety_CylindricalWithInvalidCargo() {
        System.out.println("\n[TC2] Cylindrical Invalid Cargo:");
        List<GoodsBogie> list = Arrays.asList(
                new GoodsBogie("Cylindrical", "Coal")
        );
        System.out.println("  Result: " + isTrainSafe(list));
    }

    // TC3: Non-cylindrical allowed
    public static void testSafety_NonCylindricalBogiesAllowed() {
        System.out.println("\n[TC3] Non-Cylindrical Allowed:");
        List<GoodsBogie> list = Arrays.asList(
                new GoodsBogie("Open", "Coal"),
                new GoodsBogie("Box", "Grain")
        );
        System.out.println("  Result: " + isTrainSafe(list));
    }

    // TC4: Mixed with violation
    public static void testSafety_MixedBogiesWithViolation() {
        System.out.println("\n[TC4] Mixed With Violation:");
        List<GoodsBogie> list = Arrays.asList(
                new GoodsBogie("Cylindrical", "Petroleum"),
                new GoodsBogie("Cylindrical", "Coal")
        );
        System.out.println("  Result: " + isTrainSafe(list));
    }

    // TC5: Empty list
    public static void testSafety_EmptyBogieList() {
        System.out.println("\n[TC5] Empty List:");
        List<GoodsBogie> list = new ArrayList<>();
        System.out.println("  Result: " + isTrainSafe(list));
    }

    // -------------------------------------------------------
    // MAIN METHOD
    // -------------------------------------------------------
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");
        System.out.println("UC12: Safety Compliance Check (Streams allMatch)\n");

        // Step 1: Create Goods Bogies
        List<GoodsBogie> bogies = new ArrayList<>();

        bogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        bogies.add(new GoodsBogie("Rectangular", "Coal"));
        bogies.add(new GoodsBogie("Open", "Grain"));
        bogies.add(new GoodsBogie("Cylindrical", "Petroleum")); // valid

        // Step 2: Display & Validate
        displaySafety(bogies);

        // Step 3: Run Test Cases
        System.out.println("\n==========================================");
        System.out.println("Running Safety Test Cases");
        System.out.println("==========================================");

        testSafety_AllBogiesValid();
        testSafety_CylindricalWithInvalidCargo();
        testSafety_NonCylindricalBogiesAllowed();
        testSafety_MixedBogiesWithViolation();
        testSafety_EmptyBogieList();

        System.out.println("\n==========================================");
        System.out.println("All Tests Completed");
        System.out.println("==========================================");

        System.out.println("\nProgram continues...");
    }
}