
import java.util.HashMap;

/**
 * Утасны дугаарын бүртгэл хөтлөх класс (HashMap ашиглана).
 *
 * @author Khangaikhuu
 */
public class PhoneBook {
    private HashMap<String, String> contacts;

    public PhoneBook() {
        // TODO 1: contacts талбарыг шинэ HashMap болгож үүсгэнэ үү (Bayartsetseg)
        contacts = new HashMap<>();
    }

    // TODO 2: saveContact гэдэг нэртэй method бичнэ үү (Shoovdor)
    // (String name, String phoneNumber) -> void
    // Хэрэв name болон phoneNumber хоёулаа null биш бол contacts дотор
    // тухайн нэрээр утасны дугаарыг хадгална (хэрэв нэр нь өмнө нь байсан бол шинэ дугаараар шинэчилнэ).
    public void saveContact(String name, String phoneNumber){
        if(name != null && phoneNumber != null){
            contacts.put(name, phoneNumber);
        }
    }

    // TODO 3: lookupNumber гэдэг нэртэй method бичнэ үү (Bilguundelger)
    // String -> String (name гэдэг параметр авна)
    // Хэрэв contacts дотор тухайн нэр байвал (containsKey) харгалзах утасны дугаарыг буцаана.
    // Байхгүй бол "Дугаар олдсонгүй" гэсэн текст буцаана.
    public String lookupNumber(String name){
        if(contacts.containsKey(name)){
            return contacts.get(name);
        }
        return "Contact not found";
    }
    

    // TODO 4: getTotalContacts гэдэг нэртэй method бичнэ үү (Mungunkhulug)
    // () -> int 
    // Нийт хадгалагдсан хүний тоог буцаана.
    public int getTotalContacts(){
        return contacts.size();
    }
}