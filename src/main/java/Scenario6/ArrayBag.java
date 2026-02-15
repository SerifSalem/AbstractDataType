package Scenario6;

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

// Scenario 5: add these two methods
    @Override
    public int getFrequencyOf(Building anEntry) {
        // Count how many times anEntry appears in the bag
        int counter = 0;
        for (int i = 0; i < numberOfEntries; i++) {
            if (anEntry.equals(bag[i])) {
                counter++;
            }
        }
        return counter;
    }

    @Override
    public boolean contains(Building anEntry) {
        // Return true if we find a matching entry in the bag
        for (int i = 0; i < numberOfEntries; i++) {
            if (anEntry.equals(bag[i])) {
                return true;
            }
        }
        return false;
    }

// EXERCISE: Implement the remaining Bag methods
// Complete the methods below using the instructions provided

    @Override
    public Building remove() {
        /* MISSION:
         * Remove and return an unspecified Building from the bag.
         * Since a bag has no order, remove the last element.
         * TASK:
         * 1. If the bag is empty, return null.
         * 2. Otherwise:
         *      - Store the last element in a temporary variable.
         *      - Set the last array position to null.
         *      - Decrease numberOfEntries by 1.
         *      - Return the removed element. */

        return null;   // Replace this line
    }

    @Override
    public boolean remove(Building anEntry) {
        /* MISSION:
         * Remove one occurrence of the specified Building from the bag.
         * TASK:
         * 1. Find the index of the first occurrence of anEntry.
         *    (Use equals() for comparison.)
         * 2. If the entry is not found, return false.
         * 3. If found:
         *      - Replace that position with the last element in the bag.
         *      - Set the last position to null.
         *      - Decrease numberOfEntries.
         *      - Return true. */

        return false;   // Replace this line
    }

    @Override
    public void clear() {
        /* MISSION:
         * Remove all elements from the bag.
         * TASK:
         * 1. Loop from index 0 to numberOfEntries - 1.
         * 2. Set each array position to null.
         * 3. Set numberOfEntries to 0. */
    }

// HELPER METHOD
    private int getIndexOf(Building anEntry) {
        /* MISSION:
         * Find the index of the first occurrence of a Building in the bag.
         * TASK:
         * 1. Loop from index 0 to numberOfEntries - 1.
         * 2. If anEntry.equals(bag[i]) is true, return i.
         * 3. If no match is found, return -1. */

        return -1;   // Replace this line
    }
}

