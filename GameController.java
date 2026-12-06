import java.util.ArrayList;
import java.util.Scanner;

public class GameController {
    private Scanner input;
    private boolean isRunning;
    private ArrayList<Character> characters;
    private ArrayList<Item> items;

    public GameController() {
        input = new Scanner(System.in);
        isRunning = true;
        characters = new ArrayList<>();
        items = new ArrayList<>();
    }

    public void showMainMenu() {
        while (isRunning) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1 - Create Character");
            System.out.println("2 - View Characters");
            System.out.println("3 - Create Item");
            System.out.println("4 - View Items");
            System.out.println("5 - Use Character Special Abilities");
            System.out.println("6 - Exit");
            System.out.print("Choose an option: ");

            String choice = input.nextLine();

            if (choice.equals("1")) {
                createCharacter();
            } else if (choice.equals("2")) {
                viewCharacters();
            } else if (choice.equals("3")) {
                createItem();
            } else if (choice.equals("4")) {
                viewItems();
            } else if (choice.equals("5")) {
                triggerSpecialAbilities();
            } else if (choice.equals("6")) {
                System.out.println("\nExiting game. Goodbye!");
                isRunning = false;
            } else {
                System.out.println("\nInvalid choice. Please type 1, 2, 3, 4, 5, or 6.");
            }
        }
        input.close();
    }

    private void createCharacter() {
        System.out.println("\n--- Create New Character ---");
        System.out.println("Select Character Type:");
        System.out.println("1 - Warrior");
        System.out.println("2 - Hacker");
        System.out.println("3 - Explorer");
        System.out.print("Choose type (1-3): ");
        String typeChoice = input.nextLine();

        System.out.print("Enter character name: ");
        String name = input.nextLine();

        System.out.print("Enter starting health: ");
        int health = input.nextInt();

        System.out.print("Enter starting level: ");
        int level = input.nextInt();

        Character newCharacter;

        if (typeChoice.equals("1")) {
            System.out.print("Enter armor rating: ");
            int armorRating = input.nextInt();
            input.nextLine(); // Clear newline buffer
            newCharacter = new Warrior(name, health, level, armorRating);
        } else if (typeChoice.equals("2")) {
            System.out.print("Enter tech skill: ");
            int techSkill = input.nextInt();
            input.nextLine(); // Clear newline buffer
            newCharacter = new Hacker(name, health, level, techSkill);
        } else if (typeChoice.equals("3")) {
            System.out.print("Enter stamina: ");
            int stamina = input.nextInt();
            input.nextLine(); // Clear newline buffer
            newCharacter = new Explorer(name, health, level, stamina);
        } else {
            input.nextLine(); // Clear newline buffer
            System.out.println("Invalid type selected. Creating a standard Character.");
            newCharacter = new Character(name, "Adventurer", health, level);
        }

        characters.add(newCharacter);
        System.out.println(newCharacter.getRole() + " '" + newCharacter.getName() + "' added successfully!");
    }

    private void viewCharacters() {
        System.out.println("\n--- Saved Characters ---");
        if (characters.isEmpty()) {
            System.out.println("No characters have been created yet.");
        } else {
            for (int i = 0; i < characters.size(); i++) {
                System.out.print((i + 1) + ". ");
                characters.get(i).displayInfo(); // Polymorphic call
            }
        }
    }

    private void triggerSpecialAbilities() {
        System.out.println("\n--- Character Special Abilities ---");
        if (characters.isEmpty()) {
            System.out.println("No characters available. Create at least one character first.");
        } else {
            for (Character character : characters) {
                character.performSpecialAbility(); // Polymorphic call
            }
        }
    }

    private void createItem() {
        System.out.println("\n--- Create New Item ---");
        System.out.print("Enter item name: ");
        String name = input.nextLine();

        System.out.print("Enter item type (e.g., Weapon, Potion, Shield): ");
        String type = input.nextLine();

        System.out.print("Enter power value: ");
        int powerValue = input.nextInt();
        input.nextLine(); // Clear newline buffer

        Item newItem = new Item(name, type, powerValue);
        items.add(newItem);

        System.out.println("Item '" + newItem.getName() + "' added to inventory!");
    }

    private void viewItems() {
        System.out.println("\n--- Saved Items ---");
        if (items.isEmpty()) {
            System.out.println("No items have been created yet.");
        } else {
            for (int i = 0; i < items.size(); i++) {
                System.out.print((i + 1) + ". ");
                items.get(i).displayInfo();
            }
        }
    }
}
