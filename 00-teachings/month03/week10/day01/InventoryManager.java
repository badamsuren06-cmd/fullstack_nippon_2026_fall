import java.util.HashMap;

/**
 * Дэлгүүрийн барааны үлдэгдлийг хянах класс (HashMap ба getOrDefault ашиглана).
 *
 * @author Khangaikhuu
 */
public class InventoryManager {
    private HashMap<String, Integer> stock;

    public InventoryManager() {
        // TODO 1: stock талбарыг шинэ HashMap болгож үүсгэнэ үү
        stock = new HashMap<>();
    }

    // TODO 2: restockItem гэдэг нэртэй method бичнэ үү
    // (String itemName, int quantity) -> void
    // Хэрэв itemName != null БА quantity > 0 бол:
    // stock.getOrDefault(itemName, 0) ашиглан одоогийн тоог аваад,
    // дээр нь quantity-г нэмж stock дотор шинэчилж хадгална.
    public void restockItem(String itemName, int quantity) {
        if (itemName != null && quantity > 0) {
            int currentQty = stock.getOrDefault(itemName, 0);
            stock.put(itemName, currentQty + quantity);
        }
    }

    // TODO 3: sellItem гэдэг нэртэй method бичнэ үү
    // (String itemName, int quantity) -> boolean
    // Одоогийн үлдэгдлийг getOrDefault(itemName, 0)-оор авна.
    // Хэрэв quantity > 0 БА одоогийн үлдэгдэл >= quantity бол
    // үлдэгдлээс quantity-г хасаж хадгалаад true буцаана.
    // Хүрэлцэхгүй бол юу ч өөрчлөхгүйгээр false буцаана.
    public boolean sellItem(String itemName, int quantity){
        int s = stock.getOrDefault(itemName, 0);
        if (quantity > 0 && s >= quantity){
            s = s - quantity;
            stock.put(itemName, s);
            return true;
        }
        return false;
    }

    // TODO 4: checkStock гэдэг нэртэй method бичнэ үү
    // String -> int (itemName гэдэг параметр авна)
    // Тухайн барааны үлдэгдлийг буцаана (байхгүй бараа бол 0 буцаана).
    public int checkStock(String itemName){
        return stock.getOrDefault(itemName, 0);
    }
}