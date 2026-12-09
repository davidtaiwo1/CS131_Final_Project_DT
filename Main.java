import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

/**
 * Driver class that runs the console-based Store Inventory Management menu.
 * Handles adding products, viewing inventory totals, selling items, and catching errors.
 * 
 * @author David Taiwo
 * @version 1.0
 * CS131 Final Project
 * Fall 2026
 */
public class Main {

    /**
     * Main entry point for the Store Inventory Management application.
     * 
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        Inventory<Product> store = new Inventory<Product>();
        int choice = 0;

        while (choice != 5) {
            System.out.println("");
            System.out.println("1. Add Book");
            System.out.println("2. Add Electronic");
            System.out.println("3. View Inventory");
            System.out.println("4. Buy Item");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            try {
                choice = scnr.nextInt();

                if (choice == 1) {
                    System.out.print("Enter book title (one word or use_underscores): ");
                    String name = scnr.next();
                    System.out.print("Enter price: ");
                    double price = scnr.nextDouble();
                    System.out.print("Enter quantity: ");
                    int qty = scnr.nextInt();
                    System.out.print("Enter author: ");
                    String author = scnr.next();

                    Book newBook = new Book(name, price, qty, author);
                    store.addItem(newBook);
                    System.out.println("Book added!");
                }
                else if (choice == 2) {
                    System.out.print("Enter electronic name (one word or use_underscores): ");
                    String name = scnr.next();
                    System.out.print("Enter price: ");
                    double price = scnr.nextDouble();
                    System.out.print("Enter quantity: ");
                    int qty = scnr.nextInt();
                    System.out.print("Enter warranty months: ");
                    int months = scnr.nextInt();

                    Electronic newElectronic = new Electronic(name, price, qty, months);
                    store.addItem(newElectronic);
                    System.out.println("Electronic added!");
                }
                else if (choice == 3) {
                    ArrayList<Product> list = store.getItems();
                    int i;

                    if (list.size() == 0) {
                        System.out.println("Inventory is empty.");
                    }
                    else {
                        for (i = 0; i < list.size(); ++i) {
                            System.out.println(i + ": " + list.get(i));
                        }
                        System.out.println("Total Inventory Value: $" + store.calculateTotal());
                    }
                }
                else if (choice == 4) {
                    ArrayList<Product> list = store.getItems();
                    int i;

                    if (list.size() == 0) {
                        System.out.println("Nothing to buy, inventory is empty.");
                    }
                    else {
                        for (i = 0; i < list.size(); ++i) {
                            System.out.println(i + ": " + list.get(i));
                        }

                        System.out.print("Enter item number to buy: ");
                        int index = scnr.nextInt();
                        System.out.print("Enter quantity to buy: ");
                        int buyQty = scnr.nextInt();

                        Product selected = list.get(index);

                        if (buyQty <= 0 || buyQty > selected.getQuantity()) {
                            throw new Exception("Not enough stock available!");
                        }

                        int remaining = selected.getQuantity() - buyQty;
                        selected.setQuantity(remaining);

                        double totalCost = selected.getFinalPrice() * buyQty;
                        System.out.println("Sold " + buyQty + " " + selected.getName() + " for $" + totalCost);
                    }
                }
                else if (choice != 5) {
                    System.out.println("Invalid choice.");
                }
            }
            catch (InputMismatchException excpt) {
                System.out.println("Invalid input! Please enter a number.");
                scnr.next();
            }
            catch (IndexOutOfBoundsException excpt) {
                System.out.println("Invalid item number!");
            }
            catch (Exception excpt) {
                System.out.println("Error: " + excpt.getMessage());
            }
        }

        System.out.println("Goodbye!");
    }//end main

}//end class