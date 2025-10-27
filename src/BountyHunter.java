public class BountyHunter extends Character {

    // Constructor: calls the constructor of the superclass Character
    public BountyHunter(String name, int age) {
        super(name, age); // Name and age are initialized in the Character class
    }

    // Override the action method to define specific behavior for BountyHunter
    // Method is called and polymorphism is demonstrated as c.action();
    @Override
    public void action() {
        System.out.println(name + " jager sit bytte"); // Uses 'name' directly which is protected in Character
        showInfo(); // Calls BountyHunter's showInfo() method
    }

    // Overrides the ShowInfo method from Character
    @Override
    public void showInfo() {
        super.showInfo(); // Calls the showInfo method of Character to display name and age
        System.out.println("Rolle: Bounty Hunter"); // Adds role information
    }

    // Unique method for BountyHunter class to demonstrate additional behavior
    public void hunt(){
        System.out.println(name + " er efter sin dusør!");
        // This method is specific to BountyHunter and not part of Character
    }
}
