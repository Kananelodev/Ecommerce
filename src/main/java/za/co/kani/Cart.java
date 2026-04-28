package za.co.kani;
import java.util.ArrayList;

public class Cart {
    ArrayList<Product> products = new ArrayList<>();
    ArrayList<Double> prices = new ArrayList<>();

    public void addItem(Product p) {
        products.add(p);
        System.out.println("New item: " + p.productName + " has been added to the cart");
    }

    public void removeItem(Product p) {
        products.remove(p);
        System.out.println("An item: " + p.productName + "has been removed");
    }

    public double getTotal() {
        for (Product p: products) {
            prices.add(p.calculateFinalPrice());
        }
        double sum = prices.stream().mapToDouble(Double::doubleValue).sum();
        return sum;
    }

    public void printReceipt() {
    System.out.println("\n======== RECEIPT ========");
    for (Product p : products) System.out.println(" " + p.productName + ": R"+ p.calculateFinalPrice());
    System.out.println("-------------------------");
    System.out.println(" TOTAL: R" + String.format("%.2f", getTotal()));
    System.out.println("=========================");
    }


}
