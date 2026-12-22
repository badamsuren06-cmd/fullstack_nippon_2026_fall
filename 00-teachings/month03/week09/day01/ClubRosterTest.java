

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class ClubRosterTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class ClubRosterTest
{
    // Nomin, Bold 2-ийг нэмээд тэгээд 2 гишүүн нэмэгдсэнийг батлаарай.
    // дараа нь Nomin-г устгахад assertTrue байгаа эсэхийг шалгаарай.
    // Дараа нь Unknown-г устгахад assertFalse байгаа эсэхийг шалгаарай.
    // Хамгийн сүүлд нь members arraylist нь 1 байгаа эсэхийг батлаарай.
    @Test
    public void testAddNumbersCapacity(){
        ClubRoster clubRoster = new ClubRoster();
        clubRoster.addMember("Nomin");
        clubRoster.addMember("Bold");
        assertEquals(2, clubRoster.getMemberCount());
        
        assertTrue(clubRoster.removeMember("Nomin"));
        assertFalse(clubRoster.removeMember("Unknown"));
        
        assertEquals(1, clubRoster.getMemberCount());

    }
}