import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

/**
 * Controls the main game loop, menu navigation, character/item collections,
 * mission execution, and input validation.
 */
public class GameController {
    private Scanner input;
    private boolean isRunning;
    private ArrayList<Character> characters;
    private ArrayList<Item> items;
    private ArrayList<Mission> missions;
    private Random random;
    private int totalScore;
    private int totalMissionsCompleted;

    public GameController() {
        input = new Scanner(System.in);
        isRunning = true;
        characters = new ArrayList<>();
        items = new ArrayList<>();
        missions = new ArrayList<>();
        random = new Random();
        totalScore = 0;
        totalMissionsCompleted = 0;

        loadDefaultMissions();
        items.add(new Item("Medkit", "Potion", 35)); // Starter healing item
    }

    private void loadDefaultMissions() {
        missions.add(new Mission(
                "Perimeter Scout",
                "Patrol the outer sector and clear minor threats.",
                1, 60, 15, "Health Potion"));
        missions.add(new Mission(
                "Data Vault Heist",
                "Bypass security protocols and extract encrypted intel.",
                2, 110, 30, "Nano Medkit"));
        missions.add(new Mission(
                "Core Boss Raid",
                "Infiltrate the central fortress and defeat the guardian.",
                3, 180, 50, "Elixir of Power"));
    }

    public void showMainMenu() {
        while (isRunning) {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1 - Create Character");
            System.out.println("2 - View Characters");
            System.out.println("3 - Create Item");
            System.out.println("4 - View Items");
            System.out.println("5 - Use Character Special Abilities");
            System.out.println("6 - Send Character on a Mission");
            System.out.println("7 - Use Item on Character");
            System.out.println("8 - View Progress & Game Status");
            System.out.println("9 - Exit");
            System.out.println("===============================");

            int choice = readInt("Choose an option (1-9): ", 1, 9);

            if (choice == 1) {
                createCharacter();
            } else if (choice == 2) {
                viewCharacters();
            } else if (choice == 3) {
                createItem();
            } else if (choice == 4) {
                viewItems();
            } else if (choice == 5) {
                triggerSpecialAbilities();
            } else if (choice == 6) {
                runMission();
            } else if (choice == 7) {
                useItemOnCharacter();
            } else if (choice == 8) {
                viewGameProgress();
            } else if (choice == 9) {
                System.out.println("\nExiting game. Final Score: " + totalScore + ". Goodbye!");
                isRunning = false;
            }
        }
        input.close();
    }

    private void createCharacter() {
        System.out.println("\n--- Create New Character ---");
        System.out.println("1 - Warrior");
        System.out.println("2 - Hacker");
        System.out.println("3 - Explorer");
        int typeChoice = readInt("Choose character type (1-3): ", 1, 3);

        String name = readNonEmptyString("Enter character name: ");
        int health = readInt("Enter starting health (10-500): ", 10, 500);
        int level = readInt("Enter starting level (1-20): ", 1, 20);

        Character newCharacter;

        if (typeChoice == 1) {
            int armorRating = readInt("Enter armor rating (1-100): ", 1, 100);
            newCharacter = new Warrior(name, health, level, armorRating);
        } else if (typeChoice == 2) {
            int techSkill = readInt("Enter tech skill (1-100): ", 1, 100);
            newCharacter = new Hacker(name, health, level, techSkill);
        } else {
            int stamina = readInt("Enter stamina (1-100): ", 1, 100);
            newCharacter = new Explorer(name, health, level, stamina);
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
                characters.get(i).displayInfo();
            }
        }
    }

    private void createItem() {
        System.out.println("\n--- Create New Item ---");
        String name = readNonEmptyString("Enter item name: ");
        String type = readNonEmptyString("Enter item type (e.g., Potion, Weapon, Shield): ");
        int powerValue = readInt("Enter power value (1-200): ", 1, 200);

        Item newItem = new Item(name, type, powerValue);
        items.add(newItem);
        System.out.println("Item '" + newItem.getName() + "' added to inventory!");
    }

    private void viewItems() {
        System.out.println("\n--- Inventory Items ---");
        if (items.isEmpty()) {
            System.out.println("Inventory is currently empty.");
        } else {
            for (int i = 0; i < items.size(); i++) {
                System.out.print((i + 1) + ". ");
                items.get(i).displayInfo();
            }
        }
    }

    private void triggerSpecialAbilities() {
        System.out.println("\n--- Character Special Abilities ---");
        if (characters.isEmpty()) {
            System.out.println("No characters available. Create at least one character first.");
        } else {
            for (Character character : characters) {
                character.performSpecialAbility();
            }
        }
    }

    private void runMission() {
        System.out.println("\n--- Mission Control ---");
        if (characters.isEmpty()) {
            System.out.println("You need at least one character before starting a mission.");
            return;
        }

        viewCharacters();
        int charIndex = readInt("Select a character to deploy (1-" + characters.size() + "): ", 1, characters.size()) - 1;
        Character chosenChar = characters.get(charIndex);

        if (!chosenChar.isAlive()) {
            System.out.println(chosenChar.getName() + " has 0 HP and cannot go on a mission. Use a healing item first!");
            return;
        }

        System.out.println("\nAvailable Missions:");
        for (int i = 0; i < missions.size(); i++) {
            System.out.print((i + 1) + ". ");
            missions.get(i).displayMission();
        }

        int missionIndex = readInt("Select a mission (1-" + missions.size() + "): ", 1, missions.size()) - 1;
        Mission chosenMission = missions.get(missionIndex);

        System.out.println("\n>>> Deploying " + chosenChar.getName() + " on '" + chosenMission.getTitle() + "'...");
        chosenChar.performSpecialAbility();

        // Calculate outcome using mission difficulty, character level, subclass bonus, and random roll
        int roll = random.nextInt(100) + 1;
        int successThreshold = 25 + (chosenMission.getDifficulty() * 15)
                - (chosenChar.getLevel() * 5)
                - chosenChar.getMissionBonus();
        int damageTaken;

        if (roll >= successThreshold) {
            damageTaken = random.nextInt(chosenMission.getDamageRisk() / 2 + 1);
            chosenChar.takeDamage(damageTaken);

            System.out.println("MISSION SUCCESS! " + chosenChar.getName() + " completed the objective!");
            System.out.println("Damage taken: " + damageTaken + " HP");
            System.out.println("XP earned: +" + chosenMission.getXpReward() + " XP");

            chosenChar.gainXp(chosenMission.getXpReward());
            chosenChar.incrementMissionsCompleted();
            totalMissionsCompleted++;
            totalScore += chosenMission.getXpReward();

            Item loot = new Item(chosenMission.getRewardItemName(), "Potion", 25 * chosenMission.getDifficulty());
            items.add(loot);
            System.out.println("Loot acquired: " + loot.getName() + " (added to inventory)");
        } else {
            damageTaken = chosenMission.getDamageRisk();
            int partialXp = chosenMission.getXpReward() / 3;
            chosenChar.takeDamage(damageTaken);

            System.out.println("MISSION FAILED! Heavy resistance forced a retreat.");
            System.out.println("Damage taken: " + damageTaken + " HP");

            if (chosenChar.isAlive()) {
                System.out.println(chosenChar.getName() + " survived and earned " + partialXp + " XP from the encounter.");
                chosenChar.gainXp(partialXp);
                totalScore += partialXp;
            } else {
                System.out.println(chosenChar.getName() + " was defeated (0 HP)! Use an item to revive them.");
            }
        }

        System.out.println("\nUpdated Character State:");
        chosenChar.displayInfo();
    }

    private void useItemOnCharacter() {
        System.out.println("\n--- Use Inventory Item ---");
        if (characters.isEmpty()) {
            System.out.println("No characters available.");
            return;
        }
        if (items.isEmpty()) {
            System.out.println("No items in inventory. Complete a mission or create an item first.");
            return;
        }

        viewCharacters();
        int charIndex = readInt("Select a character (1-" + characters.size() + "): ", 1, characters.size()) - 1;
        Character target = characters.get(charIndex);

        viewItems();
        int itemIndex = readInt("Select an item to use (1-" + items.size() + "): ", 1, items.size()) - 1;
        Item chosenItem = items.remove(itemIndex);

        if (chosenItem.getType().equalsIgnoreCase("Potion")) {
            target.heal(chosenItem.getPowerValue());
            System.out.println(target.getName() + " used " + chosenItem.getName()
                    + " and restored up to " + chosenItem.getPowerValue() + " HP!");
        } else {
            target.gainXp(chosenItem.getPowerValue());
            System.out.println(target.getName() + " trained with " + chosenItem.getName()
                    + " and gained " + chosenItem.getPowerValue() + " XP!");
        }

        System.out.println("\nUpdated Character State:");
        target.displayInfo();
    }

    private void viewGameProgress() {
        System.out.println("\n===== GAME PROGRESS & STATUS =====");
        System.out.println("Total Score: " + totalScore);
        System.out.println("Total Missions Completed: " + totalMissionsCompleted);
        System.out.println("Characters in Roster: " + characters.size());
        System.out.println("Items in Inventory: " + items.size());
        System.out.println("----------------------------------");
        viewCharacters();
        System.out.println("==================================");
    }

    // Validated input helpers to prevent crashes on invalid user input
    private int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String raw = input.nextLine().trim();
            try {
                int value = Integer.parseInt(raw);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Please enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    private String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Input cannot be blank. Please try again.");
        }
    }
}
