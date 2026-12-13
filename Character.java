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
        this.health = health;
        this.maxHealth = health;
        this.level = level;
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

    public boolean isAlive() {
        return health > 0;
    }

    // State management methods
    public void takeDamage(int amount) {
        health -= amount;
        if (health < 0) {
            health = 0;
        }
    }

    public void heal(int amount) {
        health += amount;
        if (health > maxHealth) {
            health = maxHealth;
        }
    }

    public void gainXp(int amount) {
        xp += amount;
        while (xp >= 100) {
            xp -= 100;
            level++;
            maxHealth += 15;
            health = maxHealth;
            System.out.println("*** LEVEL UP! " + name + " reached Level " + level
                    + "! Max HP increased to " + maxHealth + " and health restored! ***");
        }
    }

    public void incrementMissionsCompleted() {
        missionsCompleted++;
    }

    public void performSpecialAbility() {
        System.out.println(name + " performs a basic action.");
    }

    public void displayInfo() {
        System.out.println("Name: " + name + " | Role: " + role
                + " | HP: " + health + "/" + maxHealth
                + " | Level: " + level + " | XP: " + xp + "/100"
                + " | Missions: " + missionsCompleted);
    }
}
