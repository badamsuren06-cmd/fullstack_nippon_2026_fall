/**
 * Customer — цайны газрын дараалалд зогсох үйлчлүүлэгч.
 * Энгийн үйлчлүүлэгчид 2 минут зарцуулна; дэд классууд өөрийн хугацааг өгнө.
 */
public class Customer {
    private String name;

    /**
     * customerName нэртэй үйлчлүүлэгч; нэр null эсвэл хоосон бол IllegalArgumentException.
     * TODO: null-ийг эхэнд шалгаад throw new IllegalArgumentException("Нэр хоосон байж болохгүй").
     */
    public Customer(String customerName) {
        if (customerName == null || customerName.isEmpty()){
            throw new IllegalArgumentException("Нэр хоосон байж болохгүй");
        }
        name = customerName;
    }

    /** Үйлчлүүлэгчийн нэр. */
    public String getName() {
        return name;
    }

    /** Үйлчлэх минут. */
    public int getServiceMinutes() {
        return 2;
    }

    /** "Бат — 3 мин" */
    public String describe() {
        return name + " — " + getServiceMinutes() + " мин";
    }
}
