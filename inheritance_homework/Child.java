package inheritance_homework;

/**
 * Child class that inherits from Parent and overrides the showMessage() method.
 */
public class Child extends Parent {

    /**
     * Calls the superclass showMessage() method and then prints the Child class message.
     */
    @Override
    public void showMessage() {
        super.showMessage();
        System.out.println("Hello Child class");
    }
}
