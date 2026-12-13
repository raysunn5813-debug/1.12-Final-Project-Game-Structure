/**
 * Base parent class representing a playable character.
 * Manages core stats, health, XP leveling, and polymorphic abilities.
 */
public class Character {
    private String name;
    private String role;
    private int health;
    private int maxHealth;
    private int level;
    private int xp;
    private int missionsCompleted;

    public Character(String name, String role, int health, int level) {
        this.name = name;
        this.role = role;
        this.health = Math.max(1, health);
        this.maxHealth = this.health;
        this.level = Math.max(1, level);
        this.xp = 0;
        this.missionsCompleted = 0;
    }

    // Getters
    public String getName() { return name; }
    public String getRole() { return role; }
    public int getHealth() { return health; }
    public int getMaxHealth() { return maxHealth; }
    public int getLevel() { return level; }
    public int getXp() { return xp; }
    public int getMissionsCompleted() { return missionsCompleted; }
    public boolean isAlive() { return health > 0; }

    // State update methods
    public void takeDamage(int amount) {
        if (amount > 0) {
            health = Math.max(0, health - amount);
        }
    }

    public void heal(int amount) {
        if (amount > 0) {
            health = Math.min(maxHealth, health + amount);
        }
    }

    public void gainXp(int amount) {
        if (amount <= 0) return;
        xp += amount;
        // Automatic level-up every 100 XP
        while (xp >= 100) {
            xp -= 100;
            level++;
            maxHealth += 15;
            health = maxHealth;
            System.out.println("*** LEVEL UP! " + name + " reached Level " + level
                    + " (Max HP increased to " + maxHealth + ")! ***");
        }
    }

    public void incrementMissionsCompleted() {
        missionsCompleted++;
    }

    // Polymorphic methods overridden by subclasses
    public void performSpecialAbility() {
        System.out.println(name + " performs a basic action.");
    }

    public int getMissionBonus() {
        return 0;
    }

    public void displayInfo() {
        System.out.println("Name: " + name + " | Role: " + role
                + " | HP: " + health + "/" + maxHealth
                + " | Level: " + level + " | XP: " + xp + "/100"
                + " | Missions: " + missionsCompleted);
    }
}
