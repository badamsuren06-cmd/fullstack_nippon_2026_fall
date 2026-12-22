import java.util.HashMap;

/**
 * Room — адал явдлын нэг өрөө: тайлбар ба гарцууд.
 * Гарц бүр: чиглэл ("north", "east", ...) → хөрш өрөө.
 */
public class Room {
    private String description;
    private HashMap<String, Room> exits;

    /** roomDescription тайлбартай, гарцгүй өрөө. */
    public Room(String roomDescription) {
        description = roomDescription;
        exits = new HashMap<>();
    }

    /** Өрөөний тайлбар ("ангид" гэх мэт). */
    public String getDescription() {
        return description;
    }

    /**
     * direction зүгт neighbor өрөө рүү гарц тавина.
     * TODO: exits-д хадгал.
     */
    public void setExit(String direction, Room neighbor) {
    }

    /**
     * direction зүгийн хөрш өрөө; гарц байхгүй бол null.
     * TODO: exits-ээс ав.
     */
    public Room getExit(String direction) {
        return null;
    }

    /**
     * "Гарц: north east" — байгаа гарцууд north, east, south, west дарааллаар.
     * TODO: чиглэл бүрт containsKey-ээр шалга.
     */
    public String getExitString() {
        return "Гарц:";
    }

    /** "Чи ангид байна." ба дараагийн мөрөнд гарцууд. */
    public String getLongDescription() {
        return "Чи " + description + " байна.\n" + getExitString();
    }
}
