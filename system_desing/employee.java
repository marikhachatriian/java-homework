package system_desing;

/**
 * Represents an employee with a name and a salary.
 */
public class Employee {
    private String name;
    private double salary;

    /**
     * Creates an employee with the given name and salary.
     *
     * @param name the name of the employee
     * @param salary the salary of the employee
     */
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    /**
     * Creates an employee with a default salary of zero.
     *
     * @param name the name of the employee
     */
    public Employee(String name) {
        this(name, 0.0);
    }

    /**
     * Prints the employee's name and salary.
     */
    public void showInfo() {
        System.out.println("Name: " + name + ", Salary: " + salary);
    }
}
