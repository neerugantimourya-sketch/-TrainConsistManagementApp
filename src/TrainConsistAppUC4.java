import java.util.LinkedList;

public class TrainConsistAppUC4 {
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");
        System.out.println("UC4: Maintain Ordered Bogie IDs (LinkedList)\n");

        // Step 1: Create LinkedList for train consist
        LinkedList<String> consist = new LinkedList<>();

        // Step 2: Add bogies in order
        System.out.println("Adding Bogies to Train Consist...");
        consist.add("Engine");
        consist.add("Sleeper");
        consist.add("AC Chair");
        consist.add("Cargo");
        consist.add("Guard");

        System.out.println("Consist after initial addition:");
        displayConsist(consist);

        // Step 3: Add bogie at the beginning
        System.out.println("\nAdding 'Power Car' at the beginning (addFirst):");
        consist.addFirst("Power Car");
        displayConsist(consist);

        // Step 4: Add bogie at the end
        System.out.println("\nAdding 'Brake Van' at the end (addLast):");
        consist.addLast("Brake Van");
        displayConsist(consist);

        // Step 5: Insert Pantry Car at position 2
        System.out.println("\nInserting 'Pantry Car' at position 2:");
        consist.add(2, "Pantry Car");
        displayConsist(consist);

        // Step 6: Remove first bogie
        String removedFirst = consist.removeFirst();
        System.out.println("\nRemoved First Bogie: " + removedFirst);
        displayConsist(consist);

        // Step 7: Remove last bogie
        String removedLast = consist.removeLast();
        System.out.println("\nRemoved Last Bogie: " + removedLast);
        displayConsist(consist);

        // Step 8: Display first and last bogie
        System.out.println("\nCurrent First Bogie : " + consist.getFirst());
        System.out.println("Current Last Bogie  : " + consist.getLast());

        // Step 9: Final consist
        System.out.println("\nFinal Ordered Train Consist:");
        displayConsist(consist);
        System.out.println("Total Bogies: " + consist.size());

        System.out.println("\nProgram continues...");
    }

    // Helper method to display consist
    public static void displayConsist(LinkedList<String> consist) {
        System.out.print("  Consist: ");
        for (int i = 0; i < consist.size(); i++) {
            System.out.print(consist.get(i));
            if (i < consist.size() - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
        System.out.println("  Total Bogies: " + consist.size());
    }
}