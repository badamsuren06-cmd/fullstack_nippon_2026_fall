import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PinGeneratorTest {

    @Test
    public void testInvalidLengthReturnsEmpty() {
        PinGenerator gen = new PinGenerator();
        assertEquals("", gen.createPin(0));
        assertEquals("", gen.createPin(-3));
        assertEquals(0, gen.getTotalGenerated());
    }

    @Test
    public void testCreatePinLengthAndDigitsOnly() {
        // TODO 1: 6 оронтой ПИН код үүсгэж (createPin(6)), урт нь 6 мөн эсэхийг,
        PinGenerator gen = new PinGenerator();
        String pin = gen.createPin(6);
        assertEquals(6, pin.length());
        for (int i = 0; i < pin.length(); i++) {
            assertTrue(Character.isDigit(pin.charAt(i)));
        }
        assertEquals(1, gen.getTotalGenerated());
        // тэмдэгт бүр нь цифр (Character.isDigit(...)) эсэхийг, мөн getTotalGenerated() == 1 болсныг шалгана уу.
    }

    @Test
    public void testWasGeneratedUsesEquals() {
        PinGenerator gen = new PinGenerator();
        String pin = gen.createPin(4);
        assertTrue(gen.wasGenerated(new String(pin)));
        assertFalse(gen.wasGenerated("99999"));
        assertFalse(gen.wasGenerated(null));
        // TODO 2: 4 оронтой ПИН код үүсгээд, wasGenerated(new String(pin)) нь true буцаахыг,
        // харин үүсгээгүй "99999" болон null дамжуулахад false буцаахыг шалгана уу.
    }
}