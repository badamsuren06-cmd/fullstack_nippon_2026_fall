/**
 * CoffeeCustomer — кофе авах үйлчлүүлэгч: 3 минут.
 */
public class CoffeeCustomer extends Customer {

    /** customerName нэртэй, кофе авах үйлчлүүлэгч. */
    public CoffeeCustomer(String customerName) {
        super(customerName);
    }

    /** Кофе: 3 минут. */
    @Override
    public int getServiceMinutes() {
        return 3;
    }
}
