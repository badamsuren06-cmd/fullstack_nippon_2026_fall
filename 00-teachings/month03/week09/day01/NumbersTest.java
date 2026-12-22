

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class NumbersTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class NumbersTest
{
    @Test
    public void testAddNumbersCapacity(){
        Numbers numbers = new Numbers();
        assertEquals(0, numbers.getMemberCount());
        // add 2 numbers and test with getMemberCount
        numbers.addNumbers(10);
        numbers.addNumbers(20);
        assertEquals(2, numbers.getMemberCount());
    }
    
    @Test
    public void testRemoveNumbers(){
        Numbers numbers = new Numbers();
        assertEquals(0, numbers.getMemberCount());
        // add 2 numbers and test with getMemberCount
        numbers.addNumbers(10);
        numbers.addNumbers(20);
        assertEquals(2, numbers.getMemberCount());
        
        numbers.deleteMemberByIndex(0);
        assertEquals(1, numbers.getMemberCount());

        numbers.deleteMemberByIndex(0);
        assertEquals(0, numbers.getMemberCount());
    }
}