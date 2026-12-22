import java.util.Random;

public class DeckShuffler {
    private String[] items;
    private int nextIndex;
    private Random rand;

    public DeckShuffler(String[] sourceItems) {
        // TODO 1: sourceItems массивыг хуулж items-д хадгална, nextIndex = 0, rand = new Random()
    }

    public void shuffle() {
        // TODO 2: Fisher-Yates алгоритмаар items массивыг хольж, nextIndex = 0 болгоно уу
        // Санамж: i нь items.length - 1 ээс 1 хүртэл ухарна, j = rand.nextInt(i + 1)
    }

    public String drawNext() {
        // TODO 3: nextIndex < items.length бол тухайн элементийг буцааж nextIndex-ийг нэмнэ
        return null;
    }

    public int getRemainingCount() {
        return items.length - nextIndex;
    }
}