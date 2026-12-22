import java.util.Random;

/**
 * Simulation — цайны газрыг минут минутаар алхуулна.
 * Минут бүр: arrivalChance хувийн магадлалтай шинэ хүн ирнэ, лангуу нэг минут ажиллана.
 */
public class Simulation {
    private Cafe cafe;
    private Random random;
    private int arrivalChance;
    private int minute;
    private int arrived;
    private int served;
    private int longestLine;
    private Customer current;
    private int minutesLeft;

    /** seed-ээр санамсаргүй тоо үүсгэнэ; arrivalChance — минут бүр хүн ирэх магадлал (0–100). */
    public Simulation(long seed, int arrivalChance) {
        cafe = new Cafe();
        random = new Random(seed);
        this.arrivalChance = arrivalChance;
    }

    /** Дараалал (тестэд хүн шууд нэмэхэд). */
    public Cafe getCafe() {
        return cafe;
    }

    /** Хэдэн минут өнгөрсөн. */
    public int getMinute() {
        return minute;
    }

    /** Хэдэн хүн ирсэн. */
    public int getArrived() {
        return arrived;
    }

    /** Хэдэн хүнд үйлчилж дууссан. */
    public int getServed() {
        return served;
    }

    /** Дарааллын хамгийн их урт. */
    public int getLongestLine() {
        return longestLine;
    }

    /**
     * name нэртэй санамсаргүй төрлийн үйлчлүүлэгч: nextInt(4) нь 0 энгийн, 1 цай, 2 кофе, 3 хоол.
     * TODO: random.nextInt(4)-оор төрлийг сонго.
     */
    public Customer randomCustomer(String name) {
        int type = random.nextInt(4);
        if (type == 0) {
            return new Customer(name);
        } else if (type == 1){
            return new TeaCustomer(name);
        } else if (type == 2) {
            return new CoffeeCustomer(name);
        } else {
            return new LunchCustomer(name);
        }
    }
    /**
     * Лангуу нэг минут ажиллана: хүнгүй бол дараагийнхыг авна, дуусвал served нэмэгдэнэ.
     * TODO: current, minutesLeft-ээр нэг минут ажилла.
     */
    public void serveOneMinute() {
        if (current == null) {
            current = cafe.serveNext();
            if (current == null){
                return;
            }
            minutesLeft = current.getServiceMinutes();
        }
        
        minutesLeft = minutesLeft - 1;
        if (minutesLeft == 0){
            served = served + 1;
            current = null;
        }
    }

    /**
     * Нэг минут: магадлалаар хүн ирнэ, дарааллын уртыг тэмдэглэнэ, лангуу ажиллана.
     * TODO: random.nextInt(100) < arrivalChance бол хүн ирнэ; longestLine; serveOneMinute; minute.
     */
    public void step() {
        if (random.nextInt(100) < arrivalChance){
            arrived = arrived + 1;
            cafe.join(randomCustomer("Үйлчлүүлэгч " + arrived)); 
        }
        if (cafe.getLineLength() > longestLine) {
            longestLine = cafe.getLineLength();
        }
        serveOneMinute();
        minute = minute + 1;
    }

    /**
     * minutes удаа step хийнэ.
     * TODO: minutes удаа step.
     */
    public void run(int minutes) {
        for(int i = 0; i < minutes; i++){
            step();
        }
    }
}
