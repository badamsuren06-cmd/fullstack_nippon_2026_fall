
/**
 * Жишээ 3 (хялбар) — overload: ижил нэртэй, өөр параметртэй гурван метод.
 * Аль метод дуудагдахыг Java параметрийн тоо, төрвөөр шийднэ.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Printer
{
    public String print(String text){
        return text;
    }
    
    /** Тоог өнцөг хаалтанд хийнэ. */
    public String print(int number){
        return "<" + number + ">";
    }
    
    /** Текстийг times удаа давтана. */
    public String print(String text, int times) {
        String result = "";
        for (int i = 0; i < times; i++) {
            result = result + text;
        }
        return result;
    }
    
    
}