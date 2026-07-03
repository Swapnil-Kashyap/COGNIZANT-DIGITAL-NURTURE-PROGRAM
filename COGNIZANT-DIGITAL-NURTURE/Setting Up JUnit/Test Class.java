import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CalculatorTest {
    
    @Test
    public void testAdd() {
        // 1. Arrange: Set up the object we are testing
        Calculator calculator = new Calculator();
        
        // 2. Act: Perform the action
        int result = calculator.add(2, 3);
        
        // 3. Assert: Verify the result matches our expectation
        assertEquals("2 + 3 should equal 5", 5, result);
    }
}