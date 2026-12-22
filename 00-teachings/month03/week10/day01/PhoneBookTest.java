

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class PhoneBookTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PhoneBookTest {

    @Test
    public void testSaveAndLookupContact() {
        PhoneBook pb = new PhoneBook();
        pb.saveContact("Сарнай", "9911-0000");
        assertEquals("9911-0000", pb.lookupNumber("Сарнай"));
        assertEquals(1, pb.getTotalContacts());
    }

    @Test
    public void testOverwriteExistingContact() {
        // TODO: "Сарнай"-д эхлээд "9911-0000", дараа нь "8811-2222" хадгалахад 
        // lookupNumber("Сарнай") нь "8811-2222" болж, getTotalContacts() нь 1 хэвээр үлдэхийг шалгана уу
        PhoneBook pb = new PhoneBook();
        pb.saveContact("Сарнай", "9911-0000");
        pb.saveContact("Сарнай", "8811-2222");
        assertEquals("8811-2222", pb.lookupNumber("Сарнай"));
        assertEquals(1, pb.getTotalContacts());
    }

    @Test
    public void testMissingContactReturnsMessage() {
        // TODO: Бүртгэлгүй нэрээр хайхад "Дугаар олдсонгүй" буцаахыг шалгана уу (Badamaa)
        PhoneBook pb = new PhoneBook();
        pb.saveContact("Сарнай", "9911-0000");
        pb.saveContact("Сарнай", "8811-2222");
        assertEquals("8811-2222", pb.lookupNumber("Сарнай"));
        assertEquals(1, pb.getTotalContacts());
        assertEquals("Contact not found", pb.lookupNumber("Badamsuren"));
    }
}