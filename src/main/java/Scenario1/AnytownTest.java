package Scenario1;
import java.util.Scanner;
import java.io.File;

public class AnytownTest {

    public static void main(String[] args) throws Exception {
        // Create an array to store 11 Building objects (Building, House, or Shop)
        Building[] buildings = new Building[11];
        // Open the text file (the file must be inside the src folder)
        Scanner fileInput = new Scanner(new File("src/buildings.txt"));
        // Read 11 lines from the file (one building per line)
        for (int i = 0; i < buildings.length; i++) {
            String line = fileInput.nextLine(); // Read one full line from the file
            // Use another Scanner to split the line using | as the delimiter
            Scanner row = new Scanner(line);
            row.useDelimiter("\\|");

            // These 3 fields exist for all building types
            String type = row.next().trim();      // "B" or "H" or "S"
            String address = row.next().trim();   // building address
            String owner = row.next().trim();     // building owner

            // If the first field is "H", create a House (extra fields: bedrooms, garage)
            if (type.equals("H")) {
                int bedrooms = row.nextInt();
                boolean hasGarage = row.nextBoolean();
                buildings[i] = new House(address, owner, bedrooms, hasGarage);

            // If the first field is "S", create a Shop (extra fields: employees, turnoverK)
            } else if (type.equals("S")) {
                int employees = row.nextInt();
                int turnoverK = row.nextInt();
                buildings[i] = new Shop(address, owner, employees, turnoverK);

            // Otherwise, create a normal Building
            } else {
                buildings[i] = new Building(address, owner);
            }

            row.close(); // close the row scanner (good practice)
        }

        fileInput.close(); // close the file scanner (good practice)

        // Print all building descriptions (polymorphism: array holds different subclasses)
        for (Building b : buildings) {
            System.out.println(b);
        }
    }
}

