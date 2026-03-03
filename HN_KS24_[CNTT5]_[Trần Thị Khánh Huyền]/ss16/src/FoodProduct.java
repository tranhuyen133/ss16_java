public class FoodProduct extends Product {
    private int discountPercent;

    public FoodProduct(String id, String name, double price, int discountPercent) {
        super(id, name, price);
        if (discountPercent < 0 || discountPercent > 100)
            throw new IllegalArgumentException("discountPercent phải nằm trong [0..100]");
        this.discountPercent = discountPercent;
    }

    public int getDiscountPercent() { return discountPercent; }
    public void setDiscountPercent(int discountPercent) {
        if (discountPercent < 0 || discountPercent > 100) return;
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculateFinalPrice() {
        return price - (price * discountPercent / 100.0);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("  Type: Food | Discount: %d%%%n", discountPercent);
    }
}