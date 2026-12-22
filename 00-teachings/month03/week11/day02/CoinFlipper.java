import java.util.Random;

public class CoinFlipper {
    private Random rand;
    private int headsCount;
    private int tailsCount;

    public CoinFlipper() {
        // TODO 1: rand болон тоолууруудыг эхлүүлнэ үү
        rand = new Random();
        headsCount = 0;
        tailsCount = 0;
    }

    public String flip() {
        // TODO 2: rand.nextBoolean() ашиглан "Сүлд" эсвэл "Тоо" буцааж тоолуурыг нэмнэ үү
        // True : Suld
        // False: Too
        if (rand.nextBoolean()){
            headsCount++;
            return "Сүлд";
        } else {
            tailsCount++;
            return "Тоо";
        }
        
    }

    public int getHeadsCount() {
        return headsCount;
    }

    public int getTailsCount() {
        return tailsCount;
    }

    public void reset() {
        // TODO 3: Тоолууруудыг 0 болгоно уу
        tailsCount = 0;
        headsCount = 0;
    }
}