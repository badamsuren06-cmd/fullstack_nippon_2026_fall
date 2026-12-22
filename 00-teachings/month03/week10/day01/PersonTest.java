

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class PersonTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class PersonTest
{
     @Test
    public void personDescribesItself() {
        Person person = new Person("Номин");
        assertEquals("Хүн: Номин", person.describe());
    }

    @Test
    public void studentExtendsTheDescription() {
         Student student = new Student("Номин", "iCode");
        assertEquals("Хүн: Номин, iCode", student.describe());
    }

    @Test
    public void studentInheritsName() {
        Student student = new Student("Номин", "iCode");
        assertEquals("Номин", student.getName());
    }
    
}