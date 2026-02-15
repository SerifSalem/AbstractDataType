import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import Scenario5.*;

public class TestScenario5 {

    // Example Provided (assertEquals)
    @Test
    public void testBagSizeAfterOneAdd() {
        ArrayBag bag = new ArrayBag();
        Building house = new House("1 High St", "Ali", 3, true);

        bag.addNewEntry(house);

        assertEquals(1, bag.getCurrentSize());
    }

    // TASK 1
    // Create a test similar to the example above.
    // Add TWO Building objects to the bag then test the size.

    // TASK 2
    // Create a JUnit test using assertNotEquals().
    // After adding one Building object,
    // verify that the bag size is NOT equal to 2.

    // TASK 3
    // Create a JUnit test using assertTrue().
    // Add one Building object.
    // Test that the bag is NOT empty.

    // TASK 4
    // Create a JUnit test using assertFalse().
    // Create a new bag WITHOUT adding anything.
    // Test that the bag is not non-empty.

}

