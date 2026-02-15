package Scenario4;
import Scenario1.Building;
import Scenario2.BagInterface;

public class ArrayBag implements BagInterface {

    private Building[] bag;              // Array to store Building objects
    private int numberOfEntries;         // Current number of items in the bag
    private static final int DEFAULT_CAPACITY = 25; // Default maximum size

    public ArrayBag() {
        this(DEFAULT_CAPACITY);
    } // Default constructor

    public ArrayBag(int capacity) { // Overloaded constructor
        bag = new Building[capacity];
        numberOfEntries = 0;
    }

    @Override
    public int getCurrentSize() {
        return numberOfEntries;
    }

    @Override
    public boolean isEmpty() {
        return numberOfEntries == 0;
    }

    @Override
    public boolean addNewEntry(Building newEntry) {
        if (isArrayFull()) {return false;}
        else
        bag[numberOfEntries] = newEntry;
        numberOfEntries++;
        return true;}

    private boolean isArrayFull() {
        return numberOfEntries == bag.length;}

    @Override
    public String toString() {
        String result = "Bag contains:\n";
        for (int i = 0; i < numberOfEntries; i++) {
            result += bag[i] + "\n";}
        return result;
    }

    @Override
    public Building remove() {return null;}

    @Override
    public boolean remove(Building anEntry) {return false;}

    @Override
    public void clear() { }

    @Override
    public int getFrequencyOf(Building anEntry) {return 0;}

    @Override
    public boolean contains(Building anEntry) {return false;}
}

