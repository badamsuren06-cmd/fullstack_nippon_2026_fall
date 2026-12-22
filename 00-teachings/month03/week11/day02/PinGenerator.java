import java.util.ArrayList;
import java.util.Random;

public class PinGenerator {
    private Random rand;
    private ArrayList<String> generatedPins;

    public PinGenerator() {
        // TODO 1: rand болон generatedPins жагсаалтыг эхлүүлнэ үү
        this.rand = new Random();
        this.generatedPins = new ArrayList<>();
    }

    public String createPin(int length) {
        // TODO 2: length <= 0 бол "" буцаана.
        if (length <= 0){
            return "";
        }
        
        String pin = "";
        // Үгүй бол length удаа давтаж 0..9 санамсаргүй тоог текст рүү залгана.
        for(int i = 0; i < length; i++){
            int digit = rand.nextInt(10);
            pin = pin + digit; /// "1357"
        }
        // Үүссэн кодыг generatedPins-д хадгалаад буцаана.
        generatedPins.add(pin);
        return pin;
    }

    public boolean wasGenerated(String pin) {
        // pin = null
        if (pin == null){
            return false;
        }
        // TODO 3: generatedPins дотор pin байгаа эсэхийг .equals()-ээр шалгана уу
        for(String existing: generatedPins){
            if (existing.equals(pin)){
                return true;
            }
        }
        return false;
    }

    public int getTotalGenerated() {
        return generatedPins.size();
    }
}