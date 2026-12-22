import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class InventoryManagerTest {

    @Test
    public void testRestockAccumulatesQuantity() {
        InventoryManager inv = new InventoryManager();
        inv.restockItem("Дэвтэр", 10);
        inv.restockItem("Дэвтэр", 5);
        assertEquals(15, inv.checkStock("Дэвтэр"));
        assertEquals(0, inv.checkStock("Байхгүй бараа"));
    }

    @Test
    public void testSellItemSuccess() {
        InventoryManager inv = new InventoryManager();
        inv.restockItem("Үзэг", 20);
        assertTrue(inv.sellItem("Үзэг", 7));
        assertEquals(13, inv.checkStock("Үзэг"));
    }

    @Test
    public void testSellItemFailsWhenInsufficientStock() {
        InventoryManager inv = new InventoryManager();
        inv.restockItem("Бал", 5);
        assertFalse(inv.sellItem("Бал", 8));
        assertEquals(5, inv.checkStock("Бал"));
    }
}