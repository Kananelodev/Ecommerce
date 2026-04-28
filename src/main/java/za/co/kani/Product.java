package za.co.kani;

public abstract class Product {
    private static int totalProductsCreated = 0;
    protected String productName;
    protected int price;
    protected String category;

    public Product(String name, int price, String category) {
        this.totalProductsCreated++;
        this.productName = name;
        this.price = price;
        this.category = category;
    }

    public abstract double calculateFinalPrice();

    public String getProduct() {
        return productName;
    }

    public int getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public static int getTotalCreated() {
        return totalProductsCreated;
    }
}
