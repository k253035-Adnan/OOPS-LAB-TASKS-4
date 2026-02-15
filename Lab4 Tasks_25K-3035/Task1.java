package Lab4;

class LibraryBook {

    String title;
    double price;

    //No-argument constructor
    LibraryBook() {
        title = "Unknown";
        price = 0;
    }

    //Constructor with only title
    LibraryBook(String t) {
        title = t;
        price = 500;
    }

    //Constructor with title and price
    LibraryBook(String t, double p) {
        title = t;
        price = p;
    }

    // Method to display book details
    void display() {
        System.out.println("Title: " + title);
        System.out.println("Price: " + price);
        System.out.println("----------------------");
    }
}
public class Task1 {
    public static void main(String[] args) {
        LibraryBook book1 = new LibraryBook();
        LibraryBook book2 = new LibraryBook("Java Programming");
        LibraryBook book3 = new LibraryBook("Data Structures", 750);
        book1.display();
        book2.display();
        book3.display();
    }
}

