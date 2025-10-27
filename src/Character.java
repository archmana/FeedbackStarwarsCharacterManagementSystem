public class Character {
    // Protected attributes accessible by subclasses
    protected String name;
    protected int age;

    // Constructor to initialize name and age
    public Character(String name, int age) {
        this.age = age;
        this.name = name;


    }

    // Method to be overridden by subclasses
    public void action(){
        System.out.println("Character is doing something...");
    }

    // Method to display character information
    public void showInfo(){
        System.out.println("Name: " + name + ", Age: " + age);
    }

    // Final method that cannot be overridden.
    // Calls final goLive method for all characters with c.goLive();
    public final void goLive(){
        System.out.println(name + " is now live!");
    }
}
