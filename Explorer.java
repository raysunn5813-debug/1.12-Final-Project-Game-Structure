public class Explorer extends Character {
    private int stamina;

    public Explorer(String name, int health, int level, int stamina) {
        super(name, "Explorer", health, level);
        this.stamina = stamina;
    }

    public int getStamina() {
        return stamina;
    }

    public void setStamina(int stamina) {
        this.stamina = stamina;
    }

    @Override
    public void performSpecialAbility() {
        System.out.println(getName() + " uses Scout Terrain with " + stamina + " stamina, revealing hidden paths!");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("   -> Class Bonus | Stamina: " + stamina);
    }
}
