package Scenario3;

// Building.java
public class Building {

    private String address; private String owner;
    private static int numBuildings = 0; // Static counter (class-level)

    // Default constructor
    public Building() {this.address = ""; this.owner = "";
        numBuildings++;}

    // Overloaded constructor
    public Building(String address, String owner) {
        this.address = address;this.owner = owner;
        numBuildings++;}

    // Static accessor for the counter
    public static int getNumBuildings() {return numBuildings;}

    public String getAddress() {return this.address;}
    public void setAddress(String address) {this.address = address;}

    public String getOwner() {return this.owner;}
    public void setOwner(String owner) {this.owner = owner;}

    public String toString() {
        return this.address + " occupied by " + this.owner;
    }
}

