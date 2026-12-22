/**
 * TeaCustomer — цай авах үйлчлүүлэгч: 1 минут.
 */
public class TeaCustomer extends Customer {

    /** customerName нэртэй, цай авах үйлчлүүлэгч. */
    public TeaCustomer(String customerName) {
        super(customerName);
    }

    /** Цай хурдан: 1 минут. */
    @Override
    public int getServiceMinutes() {
        return 1;
    }
}
