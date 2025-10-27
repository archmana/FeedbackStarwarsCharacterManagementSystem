// Sith class that extends Character and implements ForceUser interface
public class Sith extends Character implements ForceUser{
    // Constructor to initialize name and age using Character's constructor
    public Sith(String name, int age) {
        super(name, age); // Name and age are initialized in the Character class
    }

    // Override the action method to define specific behavior for Sith
    // Method is called and polymorphism is demonstrated as c.action();
    @Override
    public void action() {
        System.out.println(name + " bruger støde-kraften"); // Uses 'name' directly which is protected in Character
        showInfo(); // Calls Sith's showInfo() method
    }

    // Overrides the ShowInfo method from Character
    @Override
    public void showInfo() {
        super.showInfo(); // Calls the showInfo method of Character to display name and age
        System.out.println("Rolle: Sith"); // Adds role information
    }

    // Unique method for Sith class to demonstrate additional behavior
    @Override
    public void useForce() {
        // Sith-specific implementation of using the Force
        System.out.println(name + " bruger Kraften til at kaste lyn.");
    }
}