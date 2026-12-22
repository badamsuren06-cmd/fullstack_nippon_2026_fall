

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class BookmarkListTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class BookmarkListTest
{
    @Test
    public void testAddAndRetrieveUrls() {
        BookmarkList list = new BookmarkList();
        list.addUrl("https://bluej.org");
        list.addUrl("https://github.com");
        assertEquals(2, list.getCount());
        assertEquals("https://github.com", list.getUrl(1));
    }

    @Test
    public void testBadIndexAndEmptyUrlHandled() {
        BookmarkList list = new BookmarkList();
        list.addUrl("");
        list.addUrl(null);
        assertEquals(0, list.getCount());
        assertNull(list.getUrl(-1));
        assertNull(list.getUrl(0));
    }
}