// 1. Abstract Class (Encapsulation & Abstraction)
abstract class Room {
    private String type;
    private int beds;
    private double price;

    public Room(String type, int beds, double price) {
        this.type = type;
        this.beds = beds;
        this.price = price;
    }

    public void displayDetails() {
        System.out.println("Room Type: " + type + " | Beds: " + beds + " | Price: $" + price);
    }
}

// 2. Concrete Classes (Inheritance)
class SingleRoom extends Room {
    public SingleRoom() {
        super("Single Room", 1, 100.0);
    }
}

class DoubleRoom extends Room {
    public DoubleRoom() {
        super("Double Room", 2, 180.0);
    }
}

class SuiteRoom extends Room {
    public SuiteRoom() {
        super("Suite Room", 3, 350.0);
    }
}

// 3. Main Application
public class BookMyStayApp {
    public static void main(String[] args) {
        System.out.println("--- Welcome to BookMyStayApp (UC2) ---");

        // Polmorphism: Referencing concrete objects via Abstract type
        Room single = new SingleRoom();
        Room dual = new DoubleRoom();
        Room suite = new SuiteRoom();

        // Static Availability Representation (Requirement: Use simple variables)
        int singleAvailability = 5;
        int doubleAvailability = 3;
        int suiteAvailability = 0;

        // Displaying Details and Availability
        single.displayDetails();
        System.out.println("Available: " + singleAvailability);
        System.out.println("-----------------------------------");

        dual.displayDetails();
        System.out.println("Available: " + doubleAvailability);
        System.out.println("-----------------------------------");

        suite.displayDetails();
        System.out.println("Available: " + suiteAvailability);
        System.out.println("-----------------------------------");
    }
}