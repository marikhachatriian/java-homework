package inheritance_homework;

/**
 * Subclass that inherits from SuperClass and defines its own message field.
 */
public class SubClass extends SuperClass {

    /** Message stored in the subclass */
    String message = "Hello SubClass class";

    /**
     * Prints both the SuperClass message and the SubClass message using a single object.
     */
    public void printMessages() {
        System.out.println(super.message);
        System.out.println(this.message);
    }
}
