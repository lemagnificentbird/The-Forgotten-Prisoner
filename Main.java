import java.util.Scanner;

/**
 * Provides the entry point for the dungeon game.
 */
public class Main {
    /**
     * Starts the game and handles the opening prompt.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Game game = new Game(scanner);


        System.out.println("The Dungeon awaits...");
        System.out.println(
    "  ______________________________________\n" +
    " |                                      |\n" +
    " |          THE FORGOTTEN               |\n" +
    " |             PRISONER                 |\n" +
    " |                                      |\n" +
    " |       AN ATTEMPT AT FREEDOM          |\n" +
    " |                                      |\n" +
    " |        * Venture Forward *           |\n" +
    " |                                      |\n" +
    " |        Q. Cower in Fear              |\n" +
    " |                                      |\n" +
    " |______________________________________|"
);
        System.out.println("\nPress any key to enter the dungeon... ");
        String input = scanner.nextLine().trim().toLowerCase();
        if (input.equals("q")) {
            System.out.println("Your fear overtakes you...");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException ie) {
                System.out.println(ie);
            }
            
        } else {
            game.startGame();
        }
        scanner.close();
    }
}

