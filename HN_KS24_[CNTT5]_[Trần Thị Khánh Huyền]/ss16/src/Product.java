public abstract class Product {
    protected String id;
    protected String name;
    protected double price;

    public Product(String id, String name, double price) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("id không hợp lệ");
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("name không hợp lệ");
        if (price < 0) throw new IllegalArgumentException("price không được âm");

        this.id = id.trim();
        this.name = name.trim();
        this.price = price;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) return;
        this.name = name.trim();
    }

    public void setPrice(double price) {
        if (price < 0) return;
        this.price = price;
    }

    public abstract double calculateFinalPrice();

    public void displayInfo() {
        System.out.printf("ID: %s | Name: %s | Price: %,.0f%n", id, name, price);
    }
}