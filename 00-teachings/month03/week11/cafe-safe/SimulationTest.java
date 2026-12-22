import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Simulation-ийн тест. quiet: хэн ч ирэхгүй (0%) — хүнийг тест өөрөө нэмнэ.
 */
public class SimulationTest {
    private Simulation quiet;

    @BeforeEach
    public void setUp() {
        quiet = new Simulation(42, 0);
    }

    @Test
    public void startsAtMinuteZero() {
        assertEquals(0, quiet.getMinute());
        assertEquals(0, quiet.getServed());
    }

    @Test
    public void teaIsServedInOneMinute() {
        quiet.getCafe().join(new TeaCustomer("Сараа"));
        quiet.step();
        assertEquals(1, quiet.getServed());
    }

    @Test
    public void coffeeTakesThreeMinutes() {
        quiet.getCafe().join(new CoffeeCustomer("Бат"));
        quiet.run(2);
        assertEquals(0, quiet.getServed());
        quiet.step();
        assertEquals(1, quiet.getServed());
    }

    @Test
    public void lineIsServedInOrder() {
        quiet.getCafe().join(new TeaCustomer("Сараа"));
        quiet.getCafe().join(new CoffeeCustomer("Бат"));
        quiet.run(3);
        assertEquals(1, quiet.getServed());
        quiet.step();
        assertEquals(2, quiet.getServed());
    }

    @Test
    public void runCountsMinutes() {
        quiet.run(10);
        assertEquals(10, quiet.getMinute());
    }

    @Test
    public void longestLineIsRemembered() {
        quiet.getCafe().join(new TeaCustomer("Сараа"));
        quiet.getCafe().join(new TeaCustomer("Номин"));
        quiet.getCafe().join(new TeaCustomer("Бат"));
        quiet.run(5);
        assertEquals(3, quiet.getLongestLine());
        assertEquals(0, quiet.getCafe().getLineLength());
    }

    @Test
    public void fullChanceBringsSomeoneEveryMinute() {
        Simulation busy = new Simulation(42, 100);
        busy.run(5);
        assertEquals(5, busy.getArrived());
    }

    @Test
    public void sameSeedSameStory() {
        Simulation a = new Simulation(7, 30);
        Simulation b = new Simulation(7, 30);
        a.run(60);
        b.run(60);
        assertEquals(a.getServed(), b.getServed());
        assertEquals(a.getLongestLine(), b.getLongestLine());
    }

    @Test
    public void allFourKindsAppear() {
        int tea = 0;
        int coffee = 0;
        int lunch = 0;
        int plain = 0;
        for (int i = 0; i < 100; i++) {
            int minutes = quiet.randomCustomer("x").getServiceMinutes();
            if (minutes == 1) {
                tea = tea + 1;
            } else if (minutes == 3) {
                coffee = coffee + 1;
            } else if (minutes == 5) {
                lunch = lunch + 1;
            } else {
                plain = plain + 1;
            }
        }
        assertTrue(tea > 0 && coffee > 0 && lunch > 0 && plain > 0);
    }

    @Test
    public void lunchTakesFiveMinutes() {
        quiet.getCafe().join(new LunchCustomer("Тэмүүлэн"));
        quiet.run(4);
        assertEquals(0, quiet.getServed());
        quiet.step();
        assertEquals(1, quiet.getServed());
    }

    @Test
    public void runZeroChangesNothing() {
        quiet.getCafe().join(new TeaCustomer("Сараа"));
        quiet.run(0);
        assertEquals(0, quiet.getMinute());
        assertEquals(1, quiet.getCafe().getLineLength());
    }
}
