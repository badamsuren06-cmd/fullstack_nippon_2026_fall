/**
 * Customer — цайны газрын дараалалд зогсох үйлчлүүлэгч.
 * Энгийн үйлчлүүлэгчид 2 минут зарцуулна; дэд классууд өөрийн хугацааг өгнө.
 */
public class Customer {
    private String name;

    /** customerName нэртэй үйлчлүүлэгч. */
    public Customer(String customerName) {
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
