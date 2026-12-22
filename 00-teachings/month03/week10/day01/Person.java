
/**
 * Write a description of class Person here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Person
{
    /// name private field байна
    
    // name-ийг байгуулагч функцээр авна
    
    // getName гэдэг name-ийг буцаадаг функц байна
    
    // describe гэдэг () -> String
    // Output : "Хүн: " + name;
    private String name;

    /** Нэртэй хүн. */
    public Person(String name) {
        this.name = name;
    }

    /** Нэр. */
    public String getName() {
        return name;
    }

    /** Тайлбар. */
    public String describe() {
        return "Хүн: " + getName();
    }
    
}

// Student гэдэг Person классаас удамшсан класс үүсгээд түүнийг
// school гэдэг private field-тэй байна
// public Student(String name, String school)  гэдэг байгуулагч функцтэй байна
// name-ийг ашиглан person class-ийн super-т нэмж өгнө
// 1. getSchool гэдэг функц нь school-ийн нэрийг нь буцаадаг байна
// 2. describe функцыг override хийгээд түүнийг : " Хүн: Khangai , iCode Academy" гэх мэт жишээний утгыг буцаадаг байна.
// Тус бүрт нь тест бичиж шалгана уу 



