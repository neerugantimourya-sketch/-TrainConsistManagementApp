import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// Bogie class with name and capacity
class Bogie {
    private String name;
    private int capacity;

    public Bogie(String name, int capacity) {
        this.name     = name;
        this.capacity = capacity;
    }

    public String getName()   { return name; }
    public int getCapacity()  { return capacity; }

    @Override
    public String toString() {
        return String.format("  %-20s Capacity: %d seats", name, capacity);
    }
}

public class TrainConsistAppUC7 {
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");
        System.out.println("UC7: Sort Bogies by Capacity (Comparator)\n");

        // Step 1: Create List of Bogie objects
        List<Bogie> bogies = new ArrayList<>();

        // Step 2: Add passenger bogies with capacities
        bogies.add(new Bogie("Sleeper",        72));
        bogies.add(new Bogie("AC Chair",       56));
        bogies.add(new Bogie("First Class",    18));
        bogies.add(new Bogie("Second Sitting", 108));
        bogies.add(new Bogie("AC 3 Tier",      64));
        bogies.add(new Bogie("AC 2 Tier",      46));
        bogies.add(new Bogie("Pantry Car",     10));

        // Step 3: Display bogies before sorting
        System.out.println("Bogies Before Sorting:");
        System.out.println("------------------------------------------");
        for (Bogie b : bogies) {
            System.out.println(b);
        }
        System.out.println("------------------------------------------");

        // Step 4: Sort by capacity - Ascending using Comparator
        bogies.sort(Comparator.comparingInt(Bogie::getCapacity));

        System.out.println("\nBogies Sorted by Capacity (Ascending):");
        System.out.println("------------------------------------------");
        for (Bogie b : bogies) {
            System.out.println(b);
        }
        System.out.println("------------------------------------------");

        // Step 5: Sort by capacity - Descending
        bogies.sort(Comparator.comparingInt(Bogie::getCapacity).reversed());

        System.out.println("\nBogies Sorted by Capacity (Descending):");
        System.out.println("------------------------------------------");
        for (Bogie b : bogies) {
            System.out.println(b);
        }
        System.out.println("------------------------------------------");

        // Step 6: Sort by name alphabetically
        bogies.sort(Comparator.comparing(Bogie::getName));

        System.out.println("\nBogies Sorted by Name (Alphabetical):");
        System.out.println("------------------------------------------");
        for (Bogie b : bogies) {
            System.out.println(b);
        }
        System.out.println("------------------------------------------");

        // Step 7: Display highest and lowest capacity bogie
        bogies.sort(Comparator.comparingInt(Bogie::getCapacity));
        System.out.println("\nLowest  Capacity Bogie : " + bogies.get(0).getName()
                + " (" + bogies.get(0).getCapacity() + " seats)");
        System.out.println("Highest Capacity Bogie : " + bogies.get(bogies.size() - 1).getName()
                + " (" + bogies.get(bogies.size() - 1).getCapacity() + " seats)");

        // Step 8: Total capacity
        int total = 0;
        for (Bogie b : bogies) {
            total += b.getCapacity();
        }
        System.out.println("Total Train Capacity   : " + total + " seats");
        System.out.println("Total Bogies           : " + bogies.size());

        System.out.println("\nProgram continues...");
    }
}