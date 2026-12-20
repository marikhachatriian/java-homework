package inheritance_homework;

/**
 * Represents a truck that inherits from Car and adds a cargo capacity field.
 */
public class Truck extends Car {

    private int capacity = 0;

    /**
     * Constructs a Truck with the specified passenger count and engine type,
     * keeping the default capacity of 0.
     */
    public Truck(int passengerCount, char engineType) {
        super(passengerCount, engineType);
    }

    /**
     * Constructs a Truck with the specified passenger count, engine type, and cargo capacity.
     */
    public Truck(int passengerCount, char engineType, int capacity) {
        super(passengerCount, engineType);
        this.capacity = capacity;
    }

    /**
     * Returns the cargo capacity of the truck.
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Sets the cargo capacity of the truck.
     */
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
}
