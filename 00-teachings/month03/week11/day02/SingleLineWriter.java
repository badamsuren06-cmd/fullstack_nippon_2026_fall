import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class SingleLineWriter {

    public boolean writeRow(String filePath, String text) {
        // TODO 1: filePath == null эсвэл text == null бол false буцаана уу.
        if(filePath == null || text == null){
            return false;
        }

        // TODO 2: try-catch (IOException) ашиглан PrintWriter-ээр text-ийг бичээд true буцаана уу.
        // C:Documents/text.txt
        
        try (PrintWriter out = new PrintWriter(new FileWriter(filePath))) {
            out.println(text);
            return true;
        } catch (IOException io) {
            return false;
        }
    }
}