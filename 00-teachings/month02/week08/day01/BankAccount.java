
/**
 * Write a description of class BankAccount here.
 *
 * @author Khangaikhuu
 * @version (a version number or a date)
 */
public class BankAccount
{
    // balance field
    private double balance;

    public BankAccount(){
        balance = 0.0;
    }

    // getBalance гэдэг нэртэй balance-ийг буцаадаг функц бичнэ үү
    // () -> double
    public double getBalance(){
        return balance;
    }
    // deposit гэдэг нэртэй 
    // double -> void (amount гэдэг параметр авдаг байна)
    // энэхүү функц нь хэрвээ amount > 0 их байвал balance-ийг тухайн утгаар нэмдэг байна
    // хэрвээ хасах утга байвал
    // "Алдаа: 0-ээс их дүн оруулна уу!" гэж хэвлэдэг байна
    public void deposit(double amount){
        if (amount > 0){
            balance = balance + amount;
        } else {
            System.out.println("Алдаа: 0-ээс их дүн оруулна уу!");
        }
    }

}