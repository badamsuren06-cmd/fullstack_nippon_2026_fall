

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class GymLockerRowTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class GymLockerRowTest
{
    @Test
    public void testAllLockersInitiallyFree() {
        GymLockerRow row = new GymLockerRow(5);
        assertEquals(0, row.countOccupied());
    }

    @Test
    public void testAssignLockerAndPreventOverwrite() {
        GymLockerRow row = new GymLockerRow(5);
        assertTrue(row.assignLocker(1, "Бат"));
        assertFalse(row.assignLocker(1, "Сараа")); // Эзэнтэй шүүгээ
        assertEquals(1, row.countOccupied());
    }

    @Test
    public void testInvalidIndexOrNullRejected() {
        GymLockerRow row = new GymLockerRow(3);
        assertFalse(row.assignLocker(3, "Тэмүүлэн"));
        assertFalse(row.assignLocker(0, null));
        assertEquals(0, row.countOccupied());
    }
}