
/**
 * Write a description of class Electricitybill here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ElectricityBill  
{
    private String consumerName;
    private int unitsConsumed;

    // Constructor
    public ElectricityBill(String consumerName, int unitsConsumed) {
        this.consumerName = consumerName;
        this.unitsConsumed = unitsConsumed;
    }

    // Setter
    public void setUnitsConsumed(int unitsConsumed) {
        this.unitsConsumed = unitsConsumed;
    }

    // Getter
    public int getUnitsConsumed() {
        return unitsConsumed;
    }

    // Calculate bill
    public double calculateBill() {
        if (unitsConsumed <= 100) {
            return unitsConsumed * 5;
        } else {
            return (100 * 5) + ((unitsConsumed - 100) * 8);
        }
    }

    public void displayBill() {
        System.out.println("Consumer Name: " + consumerName);
        System.out.println("Units Consumed: " + unitsConsumed);
        System.out.println("Total Bill: " + calculateBill());
    }
}