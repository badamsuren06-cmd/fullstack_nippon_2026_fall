import java.util.HashMap;
import java.util.ArrayList;
/**
 * Write a description of class Dictionary here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Dictionary
{
    private HashMap<String, Integer> counts;
    private ArrayList<String> words;
    
    public Dictionary(){
        // words дээр шинэ arrayList үүсгэнэ үү
        words = new ArrayList();
        // counts дээр шинэ Hashmap үүсгэнэ үү
        counts = new HashMap<>();
    }
    
    public void add(String sentence){
        String sentenceWithoutSpace = sentence.trim();// өгүүлбэрийг хоосон зайгүй болгох
        String[] parts = sentenceWithoutSpace.split("\\s+"); // үсэг болгоноор нь задлаад array болгох
        for(int i = 0; i < parts.length; i++){
            String word = parts[i].toLowerCase();
            if(word.isEmpty()){
                continue;
            }
            Integer seen = counts.get(word);
            if (seen == null){
                counts.put(word, 1);
                words.add(word);
            } else {
                counts.put(word, seen + 1);
            }
        }
    }
    
    //** Тухайн үг хэдэн удаа таарсан; байхгүй бол 0. */
    // countOf : Input String , Output int
    public int countOf(String word){
        Integer seen = counts.get(word.toLowerCase());
        if (seen == null) {
            return 0;
        }
        return seen;
    }
    
    /** Хэдэн ялгаатай үг байна. */
    // distinctWords : Input: null , Output int
    public int distinctWords(){
        return counts.size();
    }
    
    /** Бүх үгийн нийт тоо. */
    public int totalWords() {
        int total = 0;
        for(String key: counts.keySet()){
            total = total + counts.get(key);
        }
        return total;
    }
    
}