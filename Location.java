public class Location {
    private String name;
    private String description;

    public Location(String name, String description) {
        this.name = name;
        this.description = description;
    }

    // Placeholder method to output room details later
    public void enterLocation() {
        System.out.println("You have entered: " + name);
        System.out.println(description);
    }
}