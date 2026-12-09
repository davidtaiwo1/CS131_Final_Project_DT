import java.util.ArrayList;

/**
 * Generic container class that stores and manages a collection of Product objects.
 * 
 * @param <T> any class type that extends Product
 * @author David Taiwo
 * @version 1.0
 * CS131 Final Project
 * Fall 2026
 */
public class Inventory<T extends Product> {
    private ArrayList<T> items; // List storing all products currently in inventory

    /**
     * Constructs an empty Inventory list.
     */
    public Inventory() {
        items = new ArrayList<T>();
    }//end constructor

    /**
     * Adds a product item to the inventory list.
     * 
     * @param item the product to add to the inventory
     */
    public void addItem(T item) {
        items.add(item);
    }//end addItem

    /**
     * Removes a product item from the inventory list by its index.
     * 
     * @param index the index position of the item to remove
     */
    public void removeItem(int index) {
        items.remove(index);
    }//end removeItem

    /**
     * Calculates the total dollar value of all items currently in inventory.
     * 
     * @return the combined final value of all stocked items
     */
    public double calculateTotal() {
        double total = 0.0;
        int i;

        for (i = 0; i < items.size(); ++i) {
            T currentItem = items.get(i);
            total = total + (currentItem.getFinalPrice() * currentItem.getQuantity());
        }

        return total;
    }//end calculateTotal

    /**
     * Gets the list of items currently stored in the inventory.
     * 
     * @return the ArrayList of stored products
     */
    public ArrayList<T> getItems() {
        return items;
    }//end getItems

}//end class