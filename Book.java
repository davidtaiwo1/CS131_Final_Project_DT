/**
 * Subclass of Product representing a book in the store inventory.
 * Applies a 10% discount to the final price and stores the book's author.
 * 
 * @author David Taiwo
 * @version 1.0
 * CS131 Final Project
 * Fall 2026
 */
public class Book extends Product {
    private String author; // The author of the book

    /**
     * Constructs a Book with a title, price, quantity, and author.
     * 
     * @param bookName the title of the book
     * @param bookPrice the base price of the book
     * @param bookQuantity the initial quantity in stock
     * @param bookAuthor the author of the book
     */
    public Book(String bookName, double bookPrice, int bookQuantity, String bookAuthor) {
        super(bookName, bookPrice, bookQuantity);
        author = bookAuthor;
    }//end constructor

    /**
     * Calculates the final price of the book after applying a 10% discount.
     * 
     * @return the discounted final price of the book
     */
    @Override
    public double getFinalPrice() {
        double discount = getPrice() * 0.10;
        double finalPrice = getPrice() - discount;
        return finalPrice;
    }//end getFinalPrice

    /**
     * Returns a formatted string representation of the book.
     * 
     * @return string containing book details and author
     */
    @Override
    public String toString() {
        return "Book: " + super.toString() + " | Author: " + author;
    }//end toString

}//end class