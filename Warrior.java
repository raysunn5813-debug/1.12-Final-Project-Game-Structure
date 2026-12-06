public class Warrior extends Character {
    private int armorRating;

    public Warrior(String name, int health, int level, int armorRating) {
        super(name, "Warrior", health, level);
        this.armorRating = armorRating;
    }

    public int getArmorRating() {
        return armorRating;
    }

    public void setArmorRating(int armorRating) {
        this.armorRating = armorRating;
    }

    @Override
    public void performSpecialAbility() {
        System.out.println(getName() + " unleashes Shield Bash, absorbing damage with " + armorRating + " armor!");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("   -> Class Bonus | Armor Rating: " + armorRating);
    }
}
