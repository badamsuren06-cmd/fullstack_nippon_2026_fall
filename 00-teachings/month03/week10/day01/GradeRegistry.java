import java.util.HashMap;
import java.util.Map;

/**
 * Оюутны кодоор (ID) шалгалтын оноог хадгалж, дундаж бодох класс (keySet ба entrySet ашиглана).
 *
 * @author Khangaikhuu
 */
public class GradeRegistry {
    private HashMap<String, Integer> scores;

    public GradeRegistry() {
        // TODO 1: scores талбарыг шинэ HashMap болгож үүсгэнэ үү
        scores = new HashMap<>();
    }

    // TODO 2: recordScore гэдэг нэртэй method бичнэ үү
    // (String studentId, int score) -> void
    // Хэрэв studentId != null БА score нь 0..100 хооронд байвал scores дотор хадгална.
    public void recordScore(String studentId, int score) {
        if (studentId != null && score >= 0 && score <= 100) {
            scores.put(studentId, score);
        }
    }
    
    // TODO 3: calculateAverage гэдэг нэртэй method бичнэ үү
    // () -> double
    // Хэрэв scores хоосон (isEmpty()) бол 0.0 буцаана.
    // Үгүй бол scores.keySet() давталтаар бүх онооны нийлбэрийг бодож дунджийг (double) буцаана.
    public double calculateAverage(){
        if (scores.isEmpty()){
            return 0.0;
        } else {
            double sum = 0.0;
            for(String key: scores.keySet()){
                sum = sum + scores.get(key);
            }
            return sum / scores.size();
        }
        
    }

    // TODO 4: printAllGrades гэдэг нэртэй method бичнэ үү
    // () -> void
    // scores.entrySet() давталтаар оюутан бүрийн код болон оноог дараах форматаар хэвлэнэ:
    // "ID: " + entry.getKey() + " -> Оноо: " + entry.getValue()
    public void printAllGrades() {
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            System.out.println("ID: " + entry.getKey() + " -> Оноо: " + entry.getValue());
        }
    }
}