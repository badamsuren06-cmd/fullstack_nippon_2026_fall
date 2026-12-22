import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;

public class DeckShufflerTest {

    @Test
    public void testNullSourceArray() {
        DeckShuffler emptyDeck = new DeckShuffler(null);
        assertEquals(0, emptyDeck.getRemainingCount());
        assertNull(emptyDeck.drawNext());
    }

    @Test
    public void testShufflePreservesAllElementsWithoutDuplicates() {
        // TODO 1: 5 ялгаатай хөзөртэй массив үүсгэж DeckShuffler объект байгуулна уу.
        // shuffle() дуудсаны дараа drawNext() методыг null буцаатал давтан дуудаж,
        // нийт 5 хөзөр гарч ирсэн болон ямар ч давхардал үүсээгүйг шалгана уу.
    }

    @Test
    public void testReshuffleResetsDeck() {
        // TODO 2: 3 элементтэй хөзрөөс 2-ийг drawNext()-ээр сугалсны дараа getRemainingCount() 1 болохыг,
        // харин дахин shuffle() дуудахад getRemainingCount() буцаад 3 болохыг шалгана уу.
    }
}