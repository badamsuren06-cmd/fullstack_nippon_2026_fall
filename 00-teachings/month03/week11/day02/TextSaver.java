import java.io.FileWriter;
import java.io.IOException;

public class TextSaver {

    public boolean saveText(String filePath, String content) {
        // TODO 1: filePath == null эсвэл content == null бол false буцаана уу.        
        // TODO 2: try (FileWriter fw = new FileWriter(filePath)) ашиглан
        // content-ийг файлд бичээд true буцаана уу. Алдаа гарвал false буцаана.
        if (filePath == null || content == null) {
            return false;
        }
        try (FileWriter fw = new FileWriter(filePath)) {
            fw.write(content);
            return true;
        } catch (IOException e) {
            return false;
        }
    }
    /**
     * @Test
        public void testTextSaver() throws IOException {
            TextSaver saver = new TextSaver();
            Path file = tempDir.resolve("note.txt");
    
            assertTrue(saver.saveText(file.toString(), "Сайн байна уу"));
            assertEquals("Сайн байна уу", Files.readString(file));
            assertFalse(saver.saveText(null, "Тест"));
        }
     */
}