import java.util.Random;

public class LootBox {
    private Random rand;
    private int legendaryCount;
    private int totalOpens;

    public LootBox() {
        // TODO 1: rand болон тоолууруудыг эхлүүлнэ үү
        rand = new Random();
        this.legendaryCount = 0;
        this.totalOpens = 0;
    }

    public String openBox() {
        // TODO 2: totalOpens-ийг нэмэгдүүлж, rand.nextDouble() ашиглан
        // 60% "Энгийн сэлэм", 30% "Ховор бамбай", 10% "Домогт титэм" буцаана уу
        totalOpens++;
        double r = rand.nextDouble();
        if (r < 0.60) {
            return "Энгийн сэлэм";
        } else if (r < 0.90) {
            return "Ховор бамбай";
        } else {
            legendaryCount++;
            return "Домогт титэм";
        }
    }

    public int getLegendaryCount() {
        return legendaryCount;
    }

    public int getTotalOpens() {
        return totalOpens;
    }
}