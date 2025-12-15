/**
 * Team Members: Kassim Yafeai, Divya Pulami
 * Course: CSC 210
 * Date:
 * Description:
 * This class manages ice cream store data using arrays.
 * It stores login info, item names, prices, and tax rate.
 * It also calculates cost, tax, and total for purchases.
 */

public class IcecreamStore {

    // Fields
    private String[][] credentials = {{"Baskin", "100 Chambers"}};
    private String[] itemNames = {"Vanilla", "Chocolate", "Strawberry", "Mint"};
    private double[] itemPrices = {4.50, 5.50, 5.00, 6.75};
    private final double TAX_RATE = 0.08;

    // Methods
    public String getUsername() {
        return credentials[0][0];
    }

    public String getPassword() {
        return credentials[0][1];
    }

    public String[] getItemNames() {
        return itemNames;
    }

    public double getPriceByName(String name) {
        for (int i = 0; i < itemNames.length; i++) {
            if (itemNames[i].equalsIgnoreCase(name)) {
                return itemPrices[i];
            }
        }
        return -1; // not found
    }

    public double calcCost(String name, int qty) {
        double price = getPriceByName(name);
        if (price == -1 || qty <= 0) {
            return 0.0;
        }
        return price * qty;
    }

    public double calcTax(double preTax) {
        return preTax * TAX_RATE;
    }

    public double calcTotal(double preTax) {
        return preTax + calcTax(preTax);
    }
}