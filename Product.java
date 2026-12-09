/**
 * Abstract parent class representing a general product in the store inventory.
 * Stores shared attributes and defines the abstract final price calculation.
 * 
 * @author David Taiwo
 * @version 1.0
 * CS131 Final Project
 * Fall 2026
 */
public abstract class Product {
    private String name; // The name or title of the product
    private double price; // The base price of the product
    private int quantity; // The number of units currently in stock

    /**
     * Constructs a Product with a specified name, price, and quantity.
     * 
     * @param productName the name of the product
     * @param productPrice the base price of the product
     * @param productQuantity the initial quantity in stock
     */
    public Product(String productName, double productPrice, int productQuantity) {
        name = productName;
        price = productPrice;
        quantity = productQuantity;
    }//end constructor

    /**
     * Calculates the final price of the product after any discounts or taxes.
     * 
     * @return the adjusted final price of the product
     */
    public abstract double getFinalPrice();

    /**
     * Gets the name of the product.
     * 
     * @return the current product name
     */
    public String getName() {
        return name;
    }//end getName

    /**
     * Gets the base price of the product.
     * 
     * @return the current base price
     */
    public double getPrice() {
        return price;
    }//end getPrice

    /**
     * Gets the quantity currently in stock.
     * 
     * @return the current stock quantity
     */
    public int getQuantity() {
        return quantity;
    }//end getQuantity

    /**
     * Updates the quantity currently in stock.
     * 
     * @param newQuantity the new stock quantity to set
     */
    public void setQuantity(int newQuantity) {
        quantity = newQuantity;
    }//end setQuantity

    /**
     * Returns a formatted string representation of the product.
     * 
     * @return string containing the product name, final price, and quantity
     */
    @Override
    public String toString() {
        return name + " - $" + getFinalPrice() + " (Qty: " + quantity + ")";
    }//end toString

}//end class