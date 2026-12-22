import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CoinFlipperTest {

    @Test
    public void testInitialCountsAreZero() {
        CoinFlipper coin = new CoinFlipper();
        assertEquals(0, coin.getHeadsCount());
        assertEquals(0, coin.getTailsCount());
    }

    @Test
    public void testFlipUpdatesCountsAndReturnsValidText() {
        // TODO 1: CoinFlipper объект үүсгэж, flip() методыг 100 удаа дуудна уу.
        CoinFlipper coin = new CoinFlipper();
        for(int i = 0; i < 100; i++){
            // Буцаасан утга бүр "Сүлд" эсвэл "Тоо" мөн эсэхийг assertTrue()-ээр шалгаад,
            String result = coin.flip();
            assertTrue(result.equals("Сүлд") || result.equals("Тоо"));
        }
        
        // эцэст нь getHeadsCount() + getTailsCount() == 100 байгааг баталгаажуулна уу.
        assertEquals(100, coin.getHeadsCount() + coin.getTailsCount());
    }

    @Test
    public void testResetClearsCounters() {
        // TODO 2: Зоосыг хэд хэдэн удаа шидсэний дараа reset() дуудахад
        CoinFlipper coin = new CoinFlipper();
        for(int i = 0; i < 10; i++){
            // Буцаасан утга бүр "Сүлд" эсвэл "Тоо" мөн эсэхийг assertTrue()-ээр шалгаад,
            String result = coin.flip();
            assertTrue(result.equals("Сүлд") || result.equals("Тоо"));
        }
        coin.reset();
        // getHeadsCount() болон getTailsCount() хоёулаа 0 болж тэглэгдэхийг шалгана уу.
        assertEquals(0, coin.getHeadsCount());
        assertEquals(0, coin.getTailsCount());
    }
}