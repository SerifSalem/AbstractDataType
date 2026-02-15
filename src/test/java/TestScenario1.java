import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import Scenario1.*;

public class TestScenario1 {

    // Example Provided
    @Test
    public void testHouseBedrooms() {
        House house = new House("10 Main St", "John", 3, true);
        assertEquals(3, house.getNumBedrooms());
    }

    // TASK 1
    // Create a test similar to testHouseBedrooms()
    // Use a different number of bedrooms (e.g., 5)
    // Use assertEquals to verify the value.

    // TASK 2
    // Create a JUnit test to verify that a house has a garage.
    // Use assertTrue().

    // TASK 3
    // Create a JUnit test to verify the number of employees in a Shop.
    // Use assertEquals()

}

