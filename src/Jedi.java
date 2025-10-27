// Jedi gets Character's protected name and age attributes, and implements ForceUser interface
public class Jedi  extends Character implements ForceUser{
    // Constructor to initialize name and age using Character's constructor
    public Jedi(String name, int age) {
        super(name, age);
    }

    //name is protected in Character, but can still be used here in a subclass
    // Override the action method to define specific behavior for Jedi
    // Method is called and polymorphism is demonstrated as c.action();
    @Override
    public void action() {
        System.out.println(name + " swinger lyssværdet"); // Uses 'name' directly which is protected in Character
        showInfo(); // Calls Jedi's showInfo() method
    }

    // Overrides the ShowInfo method from Character
    @Override
    public void showInfo() {
        super.showInfo(); // Calls the showInfo method of Character to display name and age
        System.out.println("Rolle: Jedi"); // Adds role information
    }

    // Unique method for Jedi class to demonstrate additional behavior
    public void meditate() {
        System.out.println(name + " mediterer for at lærer om kraften.");
        // This method is specific to Jedi and not part of Character
    }


    // The goLive method is final in the Character class and cannot be overridden
    // Attempting to override it will result in a compilation error

    /*
    @Override
    public void goLive() {
        System.out.println(name + " er nu live som en Jedi!");
    }
    */

    // Implementation of useForce method from ForceUser interface
    @Override
    public void useForce() {
        // Jedi-specific implementation of using the Force
        System.out.println(name + " bruger Kraften til at flytte objekter.");
    }

}
