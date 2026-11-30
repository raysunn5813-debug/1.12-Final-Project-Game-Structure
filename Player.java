public class Player {
    private String name;
    private int health;

    public Player(String name) {
        this.name = name;
        this.health = 100; // Starting health placeholder
    }

    // Placeholder methods for future gameplay features
    public void takeDamage(int amount) {
        health -= amount;
    }

    public void heal(int amount) {
        health += amount;
    }
}