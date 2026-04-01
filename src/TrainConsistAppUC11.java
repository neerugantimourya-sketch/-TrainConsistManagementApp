import java.util.*;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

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
public class TrainConsistAppUC11 {

    // -------------------------------------------------------
    // Regex Patterns
    // -------------------------------------------------------
    private static final Pattern TRAIN_ID_PATTERN = Pattern.compile("TRN-\\d{4}");
    private static final Pattern CARGO_CODE_PATTERN = Pattern.compile("PET-[A-Z]{2}");

    // -------------------------------------------------------
    // Validation Methods
    // -------------------------------------------------------
    public static boolean validateTrainID(String trainId) {
        if (trainId == null || trainId.isEmpty()) return false;
        Matcher matcher = TRAIN_ID_PATTERN.matcher(trainId);
        return matcher.matches();
    }

    public static boolean validateCargoCode(String cargoCode) {
        if (cargoCode == null || cargoCode.isEmpty()) return false;
        Matcher matcher = CARGO_CODE_PATTERN.matcher(cargoCode);
        return matcher.matches();
    }

    // -------------------------------------------------------
    // Display Validation Results
    // -------------------------------------------------------
    public static void validateInputs(String trainId, String cargoCode) {
        System.out.println("\n==========================================");
        System.out.println("Validating Inputs...");
        System.out.println("Train ID   : " + trainId);
        System.out.println("Cargo Code : " + cargoCode);

        boolean isTrainValid = validateTrainID(trainId);
        boolean isCargoValid = validateCargoCode(cargoCode);

        System.out.println("Train ID Valid   : " + isTrainValid);
        System.out.println("Cargo Code Valid : " + isCargoValid);
        System.out.println("==========================================");
    }

    // -------------------------------------------------------
    // Test Cases
    // -------------------------------------------------------

    public static void testRegex_ValidTrainID() {
        System.out.println("\n[TC1] Valid Train ID:");
        System.out.println("  TRN-1234 -> " + validateTrainID("TRN-1234"));
    }

    public static void testRegex_InvalidTrainIDFormat() {
        System.out.println("\n[TC2] Invalid Train ID:");
        String[] inputs = {"TRAIN12", "TRN12A", "1234-TRN"};
        for (String s : inputs) {
            System.out.println("  " + s + " -> " + validateTrainID(s));
        }
    }

    public static void testRegex_ValidCargoCode() {
        System.out.println("\n[TC3] Valid Cargo Code:");
        System.out.println("  PET-AB -> " + validateCargoCode("PET-AB"));
    }

    public static void testRegex_InvalidCargoCodeFormat() {
        System.out.println("\n[TC4] Invalid Cargo Code:");
        String[] inputs = {"PET-ab", "PET123", "AB-PET"};
        for (String s : inputs) {
            System.out.println("  " + s + " -> " + validateCargoCode(s));
        }
    }

    public static void testRegex_TrainIDDigitLengthValidation() {
        System.out.println("\n[TC5] Train ID Digit Length:");
        String[] inputs = {"TRN-123", "TRN-12345"};
        for (String s : inputs) {
            System.out.println("  " + s + " -> " + validateTrainID(s));
        }
    }

    public static void testRegex_CargoCodeUppercaseValidation() {
        System.out.println("\n[TC6] Cargo Code Uppercase:");
        System.out.println("  PET-ab -> " + validateCargoCode("PET-ab"));
    }

    public static void testRegex_EmptyInputHandling() {
        System.out.println("\n[TC7] Empty Input:");
        System.out.println("  TrainID '' -> " + validateTrainID(""));
        System.out.println("  Cargo ''   -> " + validateCargoCode(""));
    }

    public static void testRegex_ExactPatternMatch() {
        System.out.println("\n[TC8] Exact Match:");
        System.out.println("  TRN-1234X -> " + validateTrainID("TRN-1234X"));
        System.out.println("  PET-ABC   -> " + validateCargoCode("PET-ABC"));
    }

    // -------------------------------------------------------
    // MAIN METHOD
    // -------------------------------------------------------
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Train Consist Management App ===");
        System.out.println("UC11: Validate Train ID & Cargo Codes (Regex)\n");

        // Step 1: User Input
        System.out.print("Enter Train ID   : ");
        String trainId = sc.nextLine();

        System.out.print("Enter Cargo Code : ");
        String cargoCode = sc.nextLine();

        // Step 2: Validate Inputs
        validateInputs(trainId, cargoCode);

        // Step 3: Run Test Cases
        System.out.println("\n==========================================");
        System.out.println("Running Regex Test Cases");
        System.out.println("==========================================");

        testRegex_ValidTrainID();
        testRegex_InvalidTrainIDFormat();
        testRegex_ValidCargoCode();
        testRegex_InvalidCargoCodeFormat();
        testRegex_TrainIDDigitLengthValidation();
        testRegex_CargoCodeUppercaseValidation();
        testRegex_EmptyInputHandling();
        testRegex_ExactPatternMatch();

        System.out.println("\n==========================================");
        System.out.println("All Tests Completed");
        System.out.println("==========================================");

        System.out.println("\nProgram continues...");
    }
}