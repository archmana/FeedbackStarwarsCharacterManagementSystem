import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("Start:\n");

        // Create ArrayList of characters
        List<Character> characters = new ArrayList<>();
        characters.add(new Jedi("Obi-Wan Kenobi", 38));
        characters.add(new Sith("Palpatine", 65));
        characters.add(new Droid("Droideka", 2));
        characters.add(new CloneTrooper("Rex", 36));
        characters.add(new BountyHunter("Boba Fett", 35));

        // Loop through characters and call their methods
        for (Character c : characters) {
            c.action();

            // if the character is a Jedi, Sith, or BountyHunter, call their specific methods
            if (c instanceof Jedi) {
                ((Jedi) c).meditate();
            }
            if (c instanceof ForceUser) {
                ((ForceUser) c).useForce();
            }
            if (c instanceof BountyHunter) {
                ((BountyHunter) c).hunt();
            }

            // Calls final goLive method for all characters
            c.goLive();

            // Separator for readability within the loop
            System.out.println("---");
        }


    }
}