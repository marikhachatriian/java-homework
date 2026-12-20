package inheritance_homework;

/**
 * Represents a car with a specific passenger count and engine type.
 */
public class Car {

    private int passengerCount;
    private char engineType;

    /**
     * Constructs a Car object with the specified passenger count and engine type.
     */
    public Car(int passengerCount, char engineType) {
        setPassengerCount(passengerCount);
        setEngineType(engineType);
    }

    /**
     * Returns the number of passengers.
     */
    public int getPassengerCount() {
        return passengerCount;
    }

    /**
     * Sets the number of passengers. Must be at least 2.
     */
    public void setPassengerCount(int passengerCount) {
        if (passengerCount >= 2) {
            this.passengerCount = passengerCount;
        } else {
            System.out.println("Error: Passenger count cannot be less than 2.");
        }
    }

    /**
     * Returns the engine type.
     */
    public char getEngineType() {
        return engineType;
    }

    /**
     * Sets the engine type. Accepts only a single English letter ('a'-'z' or 'A'-'Z').
     */
    public void setEngineType(char engineType) {
        if ((engineType >= 'a' && engineType <= 'z') || (engineType >= 'A' && engineType <= 'Z')) {
            this.engineType = engineType;
        } else {
            System.out.println("Error: Engine type must be a single letter (a-z or A-Z).");
        }
    }
}
