public class ElectronicProduct extends Product {
    private int warrantyMonths;

    public ElectronicProduct(String id, String name, double price, int warrantyMonths) {
        super(id, name, price);
        if (warrantyMonths < 0) throw new IllegalArgumentException("warrantyMonths không được âm");
        this.warrantyMonths = warrantyMonths;
    }

    public int getWarrantyMonths() { return warrantyMonths; }
    public void setWarrantyMonths(int warrantyMonths) {
        if (warrantyMonths < 0) return;
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public double calculateFinalPrice() {
        if (warrantyMonths > 12) return price + 1_000_000;
        return price;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("  Type: Electronic | Warranty: %d months%n", warrantyMonths);
    }
}