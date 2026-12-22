import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Үйлчлүүлэгчдийн тест: төрөл бүр өөрийн хугацаатай.
 */
public class CustomerTest {

    @Test
    public void plainCustomerTakesTwo() {
        assertEquals(2, new Customer("Номин").getServiceMinutes());
    }

    @Test
    public void teaTakesOne() {
        assertEquals(1, new TeaCustomer("Сараа").getServiceMinutes());
    }

    @Test
    public void coffeeTakesThree() {
        assertEquals(3, new CoffeeCustomer("Бат").getServiceMinutes());
    }

    @Test
    public void lunchTakesFive() {
        assertEquals(5, new LunchCustomer("Тэмүүлэн").getServiceMinutes());
    }

    @Test
    public void describeUsesTheOverride() {
        assertEquals("Бат — 3 мин", new CoffeeCustomer("Бат").describe());
    }

    @Test
    public void teaDescribe() {
        assertEquals("Сараа — 1 мин", new TeaCustomer("Сараа").describe());
    }
}
