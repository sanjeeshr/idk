
/**
 * Write a description of class main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class main
{ 
    public class Main {
    public static void main(String[] args) {

        // Electricity Bill Objects
        ElectricityBill b1 = new ElectricityBill("Sanjee", 120);
        ElectricityBill b2 = new ElectricityBill("Aayush", 80);

        b1.displayBill();
        System.out.println();
        b2.displayBill();

        System.out.println("\n-----------------\n");

        // BankAccount Objects
        BankAccount acc1 = new BankAccount(101, "Sanjee", 5000);
        BankAccount acc2 = new BankAccount(102, "Aayush", 3000);

        acc1.deposit(2000);
        acc1.withdraw(1000);

        acc2.deposit(1500);
        acc2.withdraw(500);

        acc1.displayBalance();
        acc2.displayBalance();
    }
}

}