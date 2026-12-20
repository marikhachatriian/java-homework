package inheritance_homework;

/**
 * Main class to test all inheritance homework tasks.
 */
public class Main {

    /**
     * Entry point of the application.
     */
    public static void main(String[] args) {
        // --- Task 1 ---
        System.out.println("=== Task 1 ===");
        Child childObj = new Child();
        childObj.showMessage();

        // --- Task 2 ---
        System.out.println("\n=== Task 2 ===");
        SubClass subObj = new SubClass();
        subObj.printMessages();

        // --- Task 3 ---
        System.out.println("\n=== Task 3 ===");
        Truck truck = new Truck(2, 'D');
        System.out.println("Passengers: " + truck.getPassengerCount());
        System.out.println("Engine type: " + truck.getEngineType());
        System.out.println("Default capacity: " + truck.getCapacity());

        truck.setCapacity(5000);
        System.out.println("Updated capacity: " + truck.getCapacity());
    }
}
