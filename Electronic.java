/**
 * Subclass of Product representing an electronic item in the store inventory.
 * Applies an 8% tax to the final price and tracks the warranty period in months.
 * 
 * @author David Taiwo
 * @version 1.0
 * CS131 Final Project
 * Fall 2026
 */
public class Electronic extends Product {
    private int warrantyMonths; // Length of the electronic warranty in months

    /**
     * Constructs an Electronic item with a name, price, quantity, and warranty.
     * 
     * @param itemName the name of the electronic item
     * @param itemPrice the base price of the item
     * @param itemQuantity the initial quantity in stock
     * @param months the warranty duration in months
     */
    public Electronic(String itemName, double itemPrice, int itemQuantity, int months) {
        super(itemName, itemPrice, itemQuantity);
        warrantyMonths = months;
    }//end constructor

    /**
     * Calculates the final price of the electronic item after adding an 8% tax.
     * 
     * @return the taxed final price of the electronic item
     */
    @Override
    public double getFinalPrice() {
        double tax = getPrice() * 0.08;
        double finalPrice = getPrice() + tax;
        return finalPrice;
    }//end getFinalPrice

    /**
     * Returns a formatted string representation of the electronic item.
     * 
     * @return string containing electronic details and warranty months
     */
    @Override
    public String toString() {
        return "Electronic: " + super.toString() + " | Warranty: " + warrantyMonths + " months";
    }//end toString

}//end class