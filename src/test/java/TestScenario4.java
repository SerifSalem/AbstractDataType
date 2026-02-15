import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import Scenario4.*;
import Scenario1.*;

public class TestScenario4 {

    // Example Provided (assertFalse)
    @Test
    public void testBagIsNotEmptyAfterAdd() {
        ArrayBag bag = new ArrayBag();
        Building house = new House("10 Main St", "John", 3, true);

        bag.addNewEntry(house);

        assertFalse(bag.isEmpty());
    }

    // TASK 1
    // Create a test similar to the example above.
    // Instead of checking "not empty", check that a NEW bag is empty.
    // Use the suitable assert command.

    // TASK 2
    // Create a JUnit test using assertEquals().
    // Test that the current size of the bag is correct after adding two Building objects.
    // Scenario: Create a new ArrayBag - Add two House or Shop objects.
    // Use assertEquals() with getCurrentSize().

    // TASK 3
    // Create a JUnit test using assertNull().
    // According to the current implementation, remove() returns null.
    // Use assertNull() to verify the result of call remove().

}


