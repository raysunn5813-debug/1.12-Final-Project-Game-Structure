import java.util.Scanner;

public class GameController {
    private Scanner input;
    private boolean isRunning;

    public GameController() {
        input = new Scanner(System.in);
        isRunning = true;
    }

    public void showMainMenu() {
        while (isRunning) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1 - Start New Game");
            System.out.println("2 - Load Game");
            System.out.println("3 - Options");
            System.out.println("4 - Exit");
            System.out.print("Choose an option: ");
            
            String choice = input.nextLine();
            
            if (choice.equals("1")) {
                startNewGame();
            } else if (choice.equals("2")) {
                System.out.println("\n[Load Game feature coming soon...]");
            } else if (choice.equals("3")) {
                System.out.println("\n[Options menu coming soon...]");
            } else if (choice.equals("4")) {
                System.out.println("\nExiting game. Goodbye!");
                isRunning = false; // Breaks the loop
            } else {
                System.out.println("\nInvalid choice. Please type 1, 2, 3, or 4.");
            }
        }
        input.close();
    }

    // Placeholder method for future gameplay
    private void startNewGame() {
        System.out.println("\nStarting a new adventure! (Gameplay loop will go here)");
    }
}