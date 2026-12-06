public class Hacker extends Character {
    private int techSkill;

    public Hacker(String name, int health, int level, int techSkill) {
        super(name, "Hacker", health, level);
        this.techSkill = techSkill;
    }

    public int getTechSkill() {
        return techSkill;
    }

    public void setTechSkill(int techSkill) {
        this.techSkill = techSkill;
    }

    @Override
    public void performSpecialAbility() {
        System.out.println(getName() + " executes System Breach with Tech Skill " + techSkill + ", disabling enemy defenses!");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("   -> Class Bonus | Tech Skill: " + techSkill);
    }
}
