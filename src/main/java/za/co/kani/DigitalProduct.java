package za.co.kani;

public class DigitalProduct extends Product implements Discountable {
    
    private double discPercentage = 0;

    public DigitalProduct(String name, int price, String category) {
        super(name, price, category);

    }
    
    @Override
    public void applyDiscount(double percent) {
        this.discPercentage = percent;
        System.out.println("Applying discount to " + productName);
    }

    @Override
    public double getDiscountedPrice() {
        return price * (1 - discPercentage / 100);
    }

    @Override
    public double calculateFinalPrice() {
        return getDiscountedPrice();
    }
}
