import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class RandomExercisesTest {

    @Test
    public void testCoinFlipper() {
        CoinFlipper coin = new CoinFlipper();
        for (int i = 0; i < 50; i++) {
            String res = coin.flip();
            assertTrue(res.equals("Сүлд") || res.equals("Тоо"));
        }
        assertEquals(50, coin.getHeadsCount() + coin.getTailsCount());
        coin.reset();
        assertEquals(0, coin.getHeadsCount());
        assertEquals(0, coin.getTailsCount());
    }

    @Test
    public void testMultiDiceBounds() {
        MultiDice d12 = new MultiDice(12);
        assertEquals(12, d12.getSides());
        for (int i = 0; i < 100; i++) {
            int val = d12.roll();
            assertTrue(val >= 1 && val <= 12);
        }
        assertEquals(0, d12.rollSum(-3));
    }

    @Test
    public void testPinGenerator() {
        PinGenerator gen = new PinGenerator();
        String pin = gen.createPin(4);
        assertEquals(4, pin.length());
        assertTrue(gen.wasGenerated(new String(pin)));
        assertFalse(gen.wasGenerated("99999"));
        assertEquals(1, gen.getTotalGenerated());
    }

    @Test
    public void testLootBox() {
        LootBox box = new LootBox();
        for (int i = 0; i < 100; i++) {
            String item = box.openBox();
            assertTrue(
                item.equals("Энгийн сэлэм") ||
                item.equals("Ховор бамбай") ||
                item.equals("Домогт титэм")
            );
        }
        assertEquals(100, box.getTotalOpens());
        assertTrue(box.getLegendaryCount() >= 0 && box.getLegendaryCount() <= 100);
    }

    @Test
    public void testDeckShuffler() {
        String[] cards = {"Бундан", "Дөрвөлжин", "Цэцэг", "Гил"};
        DeckShuffler deck = new DeckShuffler(cards);
        deck.shuffle();
        assertEquals(4, deck.getRemainingCount());

        int drawnCount = 0;
        while (deck.drawNext() != null) {
            drawnCount++;
        }
        assertEquals(4, drawnCount);
        assertEquals(0, deck.getRemainingCount());
        assertNull(deck.drawNext());
    }
}