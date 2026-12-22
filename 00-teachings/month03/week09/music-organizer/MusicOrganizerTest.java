import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * MusicOrganizer-ийн тест. Бүгд ногоон болтол MusicOrganizer-ийг засна.
 */
public class MusicOrganizerTest {
    private MusicOrganizer organizer;

    @BeforeEach
    public void setUp() {
        organizer = new MusicOrganizer();
    }

    @Test
    public void newOrganizerIsEmpty() {
        assertEquals(0, organizer.getNumberOfSongs());
    }

    @Test
    public void addSongIncreasesCount() {
        organizer.addSong(new Song("Хаврын салхи", "Номин", 185));
        organizer.addSong(new Song("Шөнийн гэрэл", "Тэмүүлэн", 242));
        assertEquals(2, organizer.getNumberOfSongs());
    }

    @Test
    public void getSongKeepsTheOrder() {
        organizer.addSong(new Song("Хаврын салхи", "Номин", 185));
        organizer.addSong(new Song("Шөнийн гэрэл", "Тэмүүлэн", 242));
        assertEquals("Хаврын салхи", organizer.getSong(0).getTitle());
        assertEquals("Шөнийн гэрэл", organizer.getSong(1).getTitle());
    }

    @Test
    public void badIndexGivesNull() {
        assertNull(organizer.getSong(0));
        organizer.addSong(new Song("Хаврын салхи", "Номин", 185));
        assertNull(organizer.getSong(1));
        assertNull(organizer.getSong(-1));
    }

    @Test
    public void emptyTotalIsZero() {
        assertEquals(0, organizer.getTotalSeconds());
    }

    @Test
    public void totalAddsAllSongs() {
        organizer.addSong(new Song("Хаврын салхи", "Номин", 185));
        organizer.addSong(new Song("Шөнийн гэрэл", "Тэмүүлэн", 242));
        organizer.addSong(new Song("Тал нутаг", "Номин", 203));
        assertEquals(630, organizer.getTotalSeconds());
    }

    @Test
    public void countByArtistUsesEquals() {
        organizer.addSong(new Song("Хаврын салхи", "Номин", 185));
        organizer.addSong(new Song("Шөнийн гэрэл", "Тэмүүлэн", 242));
        organizer.addSong(new Song("Тал нутаг", "Номин", 203));
        // Гараас оруулсан текст шиг шинэ String объект
        assertEquals(2, organizer.countByArtist(new String("Номин")));
        assertEquals(1, organizer.countByArtist("Тэмүүлэн"));
    }

    @Test
    public void unknownArtistHasNoSongs() {
        organizer.addSong(new Song("Хаврын салхи", "Номин", 185));
        assertEquals(0, organizer.countByArtist("Болд"));
    }
}
