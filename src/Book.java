//680610734 กฤตภาส บุญเรือง
public class Book {
    String title;
    String author;
    double price;

    public Book() {
        this("Unknown title", "Unknown author", 0.0);
    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        if (price > 0)
            this.price = price;
    }

    public String getDetails() {
        return "Title: " + this.title + "\n" + "Author: " + this.author + "\n" + "Price: " + this.price;
    }

    public void updatePrice(double newPrice) {
        if (newPrice < 0) {
            System.out.println("Invalid price: " + newPrice + ". Price must not be negative.");
            return;
        }
        else this.price = newPrice;
    }

    public void applyDiscount(double discountPercentage) {
        if (discountPercentage <= 0.00 || discountPercentage >= 100.00) {
            System.out.println("Invalid discount: " + discountPercentage + "%. Discount must be greater than 0.00 and less than 100.00.");
            return;
        }
        this.price = this.price - (this.price * discountPercentage / 100.0);
        System.out.println("Applied " + discountPercentage + "% discount. Updated price: " + this.price);
    }
}
