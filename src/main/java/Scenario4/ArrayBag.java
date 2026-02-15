package Scenario3;
import Scenario1.Building;
import Scenario2.BagInterface;

// ArrayBag.java
// Skeleton implementation of Bag ADT using a fixed-size array
public class ArrayBag implements BagInterface {

    // Instance variables
    private Building[] bag;              // Array to store Building objects
    private int numberOfEntries;         // Current number of items in the bag
    private static final int DEFAULT_CAPACITY = 25; // Default maximum size

    // Default constructor (uses default capacity)
    public ArrayBag() {
        this(DEFAULT_CAPACITY);
    }

    // Constructor with user-defined capacity
    public ArrayBag(int capacity) {
        bag = new Building[capacity];
        numberOfEntries = 0;
    }

    // Returns the number of items currently in the bag
    @Override
    public int getCurrentSize() {
        return 0;
    }

    // Returns true if the bag is empty
    @Override
    public boolean isEmpty() {
        return false;
    }

    // Adds a new Building to the bag
    @Override
    public boolean addNewEntry(Building newEntry) {
        return false;
    }

    // Removes and returns an unspecified Building
    @Override
    public Building remove() {
        return null;
    }

    // Removes a specific Building from the bag
    @Override
    public boolean remove(Building anEntry) {
        return false;
    }

    // Removes all items from the bag
    @Override
    public void clear() {

    }

    // Returns the number of times a Building appears in the bag
    @Override
    public int getFrequencyOf(Building anEntry) {
        return 0;
    }

    // Returns true if the bag contains a specific Building
    @Override
    public boolean contains(Building anEntry) {
        return false;
    }

    // Returns a string representation of the bag contents
    @Override
    public String toString() {
        return "";
    }

    // Helper method to check if the array is full
    private boolean isArrayFull() {
        return false;
    }
}

