// File: InvalidCapacityException.java
class InvalidCapacityException extends Exception {
    public InvalidCapacityException(String message) {
        super(message);
    }
}

// File: PassengerBogie.java
class PassengerBogie {
    private String type;
    private int capacity;

    // Constructor with validation
    public PassengerBogie(String type, int capacity) throws InvalidCapacityException {
        if (capacity <= 0) {
            throw new InvalidCapacityException("Capacity must be greater than zero");
        }
        this.type = type;
        this.capacity = capacity;
    }

    // Getter methods
    public String getType() {
        return type;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        return type + " Bogie [Capacity=" + capacity + "]";
    }
}

// File: TrainConsistAppUC14.java
public class TrainConsistAppUC14 {
    public static void main(String[] args) {
        System.out.println("=== UC14: Handle Invalid Bogie Capacity ===\n");

        // Test invalid capacity
        try {
            PassengerBogie sleeperBogie = new PassengerBogie("Sleeper", 72);
            PassengerBogie acBogie = new PassengerBogie("AC Chair", 0); // Invalid
        } catch (InvalidCapacityException e) {
            System.out.println("Error creating bogie: " + e.getMessage());
        }

        // Test multiple valid bogies
        try {
            PassengerBogie firstClass = new PassengerBogie("First Class", 50);
            PassengerBogie acChair = new PassengerBogie("AC Chair", 60);

            System.out.println("\nMultiple valid bogies created successfully:");
            System.out.println(firstClass);
            System.out.println(acChair);
        } catch (InvalidCapacityException e) {
            System.out.println("Error creating bogie: " + e.getMessage());
        }
    }
}