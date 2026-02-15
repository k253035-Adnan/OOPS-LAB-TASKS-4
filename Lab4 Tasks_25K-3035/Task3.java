package Lab4;

class Mobile {

    String brand;
    String model;
    double price;

    // Main constructor
    Mobile(String b, String m, double p) {
        brand = b;
        model = m;
        price = p;
    }
    // Constructor with only brand and model
    Mobile(String b, String m) {
        this(b, m, 50000);
    }
    // No-argument constructor
    Mobile() {
        this("Unknown", "Unknown", 0);
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println("----------------------");
    }
}

public class Task3 {
    public static void main(String[] args) {

        // Object with no data
        Mobile m1 = new Mobile();

        // Object with brand and model only
        Mobile m2 = new Mobile("Samsung", "S23");

        // Object with full data
        Mobile m3 = new Mobile("Apple", "iPhone 15", 350000);

        m1.display();
        m2.display();
        m3.display();
    }
}

