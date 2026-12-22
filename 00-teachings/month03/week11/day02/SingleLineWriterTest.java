

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * The test class SingleLineWriterTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class SingleLineWriterTest
{
    /**
     * Default constructor for test class SingleLineWriterTest
     */
    @TempDir
    Path tempDir;

    /**
     * Sets up the test fixture.
     *
     * Called before every test case method.
     */
    @Test
    public void testSingleLineWriter() throws IOException
    {
        SingleLineWriter writer = new SingleLineWriter();
        Path file = tempDir.resolve("test.csv");
        assertTrue(writer.writeRow(file.toString(), "Ану,95"));
        List<String> lines = Files.readAllLines(file);
        assertEquals(1, lines.size());
        assertEquals("Ану,95", lines.get(0));
        assertFalse(writer.writeRow(null, "Тест"));
    }
    
    @Test
    public void testSingleLineWriterKeepFile() {
        SingleLineWriter writer = new SingleLineWriter();
        assertTrue(writer.writeRow("output_test.csv", "Ану,95"));
        assertTrue(writer.writeRow("output_test.csv", "Ану,95"));
        assertTrue(writer.writeRow("output_test.csv", "Ану,95"));
        assertTrue(writer.writeRow("output_test.csv", "Hi,95"));
    }

    /**
     * Tears down the test fixture.
     *
     * Called after every test case method.
     */
    @AfterEach
    public void tearDown()
    {
        
    }
}