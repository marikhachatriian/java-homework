package system_desing;

/**
 * Demonstrates constructor overloading and constructor chaining.
 */
public class Task3 {

    /**
     * Creates employees using different constructors and prints their information.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Employee employee1 = new Employee("Anna", 1500.0);
        Employee employee2 = new Employee("David");

        employee1.showInfo();
        employee2.showInfo();
    }
}