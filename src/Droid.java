// Droid class that inherits from Character
public class Droid extends Character {
    // Constructor: calls the constructor of the superclass Character
    public Droid(String name, int age) {
        super(name, age); // Name and age are initialized in the Character class
    }

    // Override the action method to define specific behavior for Droid
    // Method is called and polymorphism is demonstrated as c.action();
    @Override
    public void action() {
        System.out.println(name + " skyder med laser"); // Uses 'name' directly which is protected in Character
        showInfo(); // Calls Droid's showInfo() method
    }

    // Overrides the ShowInfo method from Character
    @Override
    public void showInfo() {
        super.showInfo(); // Calls the showInfo method of Character to display name and age
        System.out.println("Rolle: Droid"); // Adds role information
    }
}