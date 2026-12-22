import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Game-ийн тест: кампус дотор явах.
 */
public class GameTest {
    private Game game;

    @BeforeEach
    public void setUp() {
        game = new Game();
    }

    @Test
    public void startsOutside() {
        assertEquals("гудамжинд", game.getCurrentRoom().getDescription());
    }

    @Test
    public void goEastEntersTheLobby() {
        game.goRoom("east");
        assertEquals("iCode Академийн лоббид", game.getCurrentRoom().getDescription());
    }

    @Test
    public void wallKeepsYouInPlace() {
        assertEquals("Тэр зүгт гарц алга!", game.goRoom("west"));
        assertEquals("гудамжинд", game.getCurrentRoom().getDescription());
    }

    @Test
    public void walkToTheLibrary() {
        game.goRoom("east");
        game.goRoom("north");
        String text = game.goRoom("east");
        assertEquals("Чи номын санд байна.\nГарц: west", text);
    }
}
