public class Item {
    private String name;
    private String type;
    private int powerValue;

    public Item(String name, String type, int powerValue) {
        this.name = name;
        this.type = type;
        this.powerValue = powerValue;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getPowerValue() {
        return powerValue;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setPowerValue(int powerValue) {
        this.powerValue = powerValue;
    }

    public void displayInfo() {
        System.out.println("Item: " + name + " | Type: " + type + " | Power: " + powerValue);
    }
}