package Scenario5;

import java.io.File;
import java.util.Scanner;

public class ArrayBagTest {

    public static void main(String[] args) throws Exception {

        // i. Replace array with ArrayBag capacity 13
        ArrayBag bag = new ArrayBag(13);

        Scanner fileInput = new Scanner(new File("src/buildings.txt"));

        // ii. Read file and add each Building to the bag
        while (fileInput.hasNextLine()) {

            String line = fileInput.nextLine();
            Scanner row = new Scanner(line);
            row.useDelimiter("\\|");

            String type = row.next().trim();
            String address = row.next().trim();
            String owner = row.next().trim();

            Building b;

            if (type.equals("H")) {
                int bedrooms = row.nextInt();
                boolean hasGarage = row.nextBoolean();
                b = new House(address, owner, bedrooms, hasGarage);

            } else if (type.equals("S")) {
                int employees = row.nextInt();
                int turnoverK = row.nextInt();
                b = new Shop(address, owner, employees, turnoverK);

            } else {
                b = new Building(address, owner);
            }

            boolean added = bag.addNewEntry(b);
            System.out.println("Added? " + added);

            row.close();
        }

        fileInput.close();

        // iii. Print bag contents
        System.out.println(bag);

        // iv. Add three extra Buildings manually
        System.out.println("Adding extra buildings:");

        System.out.println(bag.addNewEntry(new Building("1 Extra St", "Owner1")));
        System.out.println(bag.addNewEntry(new Building("2 Extra St", "Owner2")));
        System.out.println(bag.addNewEntry(new Building("3 Extra St", "Owner3"))); // should be false

        // v. Final verification
        System.out.println("\nFinal Bag Contents:");
        System.out.println(bag);

// Scenario 5: added to test contains and getFrequencyof
        System.out.println("\n---- Testing contains() and getFrequencyOf() ----");
        Building existingBuilding = new Building("1 Extra St", "Any Owner");
        Building nonExistingBuilding = new Building("4 Extra St", "Owner4");

        // ---- Test contains() ----
        System.out.println("contains(1 Extra St) expected: true  ->  "
                + bag.contains(existingBuilding));
        System.out.println("contains(4 Extra St) expected: false ->  "
                + bag.contains(nonExistingBuilding));

        // ---- Test getFrequencyOf ----
        System.out.println("Frequency of 1 Extra St expected: 1  ->  "
                + bag.getFrequencyOf(existingBuilding));
    }
}

