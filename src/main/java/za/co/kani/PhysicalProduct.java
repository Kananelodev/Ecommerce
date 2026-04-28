package za.co.kani;

public class PhysicalProduct extends Product {
    private double weightKg;
    private double shipping;

    public PhysicalProduct(String name, int price, String category, double weight) {
        super(name, price, category);
        this.weightKg = weight;
        this.shipping = weight * 25.0;
    }


    @Override
    public double calculateFinalPrice() {
        return shipping + price;
    }
}
