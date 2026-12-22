import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class GradeRegistryTest {

    @Test
    public void testEmptyRegistryAverageIsZero() {
        GradeRegistry reg = new GradeRegistry();
        assertEquals(0.0, reg.calculateAverage(), 0.001);
    }

    @Test
    public void testCalculateAverageWithMultipleStudents() {
        GradeRegistry reg = new GradeRegistry();
        reg.recordScore("S01", 80);
        reg.recordScore("S02", 90);
        reg.recordScore("S03", 100);
        assertEquals(90.0, reg.calculateAverage(), 0.001);
    }

    @Test
    public void testInvalidScoreIgnoredAndOverwriteWorks() {
        GradeRegistry reg = new GradeRegistry();
        reg.recordScore("S01", 70);
        reg.recordScore("S01", 95);
        reg.recordScore("S02", -10);
        reg.recordScore("S03", 120);
        assertEquals(95.0, reg.calculateAverage(), 0.001);
    }
}