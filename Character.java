public class Character {
    private String name;
    private String role;
    private int health;
    private int level;

    public Character(String name, String role, int health, int level) {
        this.name = name;
        this.role = role;
        this.health = health;
        this.level = level;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public int getHealth() {
        return health;
    }

    public int getLevel() {
        return level;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    // Method to be overridden by subclasses
    public void performSpecialAbility() {
        System.out.println(name + " performs a basic action.");
    }

    public void displayInfo() {
        System.out.println("Name: " + name + " | Role: " + role + " | Health: " + health + " | Level: " + level);
    }
}
