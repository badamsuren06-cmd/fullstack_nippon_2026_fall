

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class DictionaryTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class DictionaryTest
{
    @Test
    public void countsEachWord() {
        Dictionary dictionary = new Dictionary();
        dictionary.add("""
        It is a long established fact that a reader will be distracted by the readable 
        content of a page when looking at its layout. The point of using Lorem Ipsum is 
        that it has a more-or-less normal distribution of letters, as opposed to using 
        Content here , content here , making it look like readable English. Many desktop publishing 
        packages and web page editors now use Lorem Ipsum as their default model text, and a search for 'lorem ipsum' 
        will uncover many web sites still in their infancy. Various versions have evolved over the years, sometimes by 
        accident, sometimes on purpose (injected humour and the like).
        """);
        assertEquals(2, dictionary.countOf("Lorem"));
        assertEquals(2, dictionary.countOf("here"));
        assertEquals(2, dictionary.countOf("as"));
        assertEquals(106, dictionary.totalWords());
    }
    
    @Test
    public void totalsAndDistinct() {
        Dictionary counter = new Dictionary();
        counter.add("a b a");
        assertEquals(2, counter.distinctWords());
        assertEquals(3, counter.totalWords());
    }
    
}