public class Location {

    private String name;
    private String type;

    public Location(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public void displayLocation() {
        System.out.println("Location Name: " + name);
        System.out.println("Location Type: " + type);
    }
}