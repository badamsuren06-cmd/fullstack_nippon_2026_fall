/**
 * Song — нэг дуу: нэр, уран бүтээлч, үргэлжлэх хугацаа (секунд).
 */
public class Song {
    private String title;
    private String artist;
    private int seconds;

    /** songTitle нэртэй, songArtist-ийн, length секунд үргэлжлэх дуу. */
    public Song(String songTitle, String songArtist, int length) {
        title = songTitle;
        artist = songArtist;
        seconds = length;
    }

    /** Дууны нэр. */
    public String getTitle() {
        return title;
    }

    /** Уран бүтээлч. */
    public String getArtist() {
        return artist;
    }

    /** Үргэлжлэх хугацаа (секунд). */
    public int getSeconds() {
        return seconds;
    }

    /** "Нэр — Уран бүтээлч (3:05)" хэлбэрийн текст. */
    public String getDetails() {
        int rest = seconds % 60;
        String twoDigits = "" + rest;
        if (rest < 10) {
            twoDigits = "0" + rest;
        }
        return title + " — " + artist + " (" + seconds / 60 + ":" + twoDigits + ")";
    }
}
