/**
 * LunchCustomer — хоол авах үйлчлүүлэгч: 5 минут.
 */
public class LunchCustomer extends Customer {

    /** customerName нэртэй, хоол авах үйлчлүүлэгч. */
    public LunchCustomer(String customerName) {
        super(customerName);
    }

    /** Хоол: 5 минут. */
    @Override
    public int getServiceMinutes() {
        return 5;
    }
}
