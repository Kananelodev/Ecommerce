package za.co.kani;

public class App {

    public static void main(String[] args) {
        User user = new User("Alice", "alice@mail.com", "s3cr3t");

        PhysicalProduct laptop = new PhysicalProduct("Laptop", 12000, "Electronics", 2.5);
        PhysicalProduct book = new PhysicalProduct("Java Book", 450, "Education", 0.8);
        PhysicalProduct chair = new PhysicalProduct("Office Chair",3200,"Furniture", 8.0);
        DigitalProduct course = new DigitalProduct("OOP Course", 999, "Education");
        DigitalProduct ebook = new DigitalProduct("Design Patterns",299,"Education");

        course.applyDiscount(20); // 20% off
        ebook.applyDiscount(10);

        Cart cart = user.getCart();
        cart.addItem(laptop); cart.addItem(book); cart.addItem(chair);
        cart.addItem(course); cart.addItem(ebook);

        cart.printReceipt();
        System.out.println("Catalogue size: " + Product.getTotalCreated());
    }
    }

