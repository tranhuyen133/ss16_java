import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        ProductRepository repo = new ProductRepository();

        repo.add(new ElectronicProduct("E01", "Laptop ASUS", 18_500_000, 24));
        repo.add(new ElectronicProduct("E02", "Tai nghe Sony", 2_900_000, 12));
        repo.add(new FoodProduct("F01", "Sữa tươi", 35_000, 10));
        repo.add(new FoodProduct("F02", "Mì gói", 5_000, 0));

        System.out.println("===== (1) DANH SÁCH SẢN PHẨM =====");
        displayProducts(repo.findAll());

        System.out.println("\n===== (2) TÌM SẢN PHẨM THEO ID =====");
        String findId = "E01";
        Product found = repo.findById(findId);
        if (found == null) {
            System.out.println("Không tìm thấy sản phẩm có ID: " + findId);
        } else {
            found.displayInfo();
            System.out.printf("  Thành tiền: %,.0f%n", found.calculateFinalPrice());
        }

        System.out.println("\n===== (3) SẮP XẾP THEO GIÁ TĂNG DẦN (PRICE GỐC) =====");
        repo.sortByBasePriceAsc();
        displayProducts(repo.findAll());

        System.out.println("\n===== (4) THỐNG KÊ SỐ LƯỢNG THEO LOẠI =====");
        Map<String, Integer> stats = repo.countByType();
        for (Map.Entry<String, Integer> e : stats.entrySet()) {
            System.out.println(e.getKey() + " = " + e.getValue());
        }
    }

    private static void displayProducts(List<Product> products) {
        if (products == null || products.isEmpty()) {
            System.out.println("(Danh sách trống)");
            return;
        }

        for (Product p : products) {
            if (p == null) continue;
            p.displayInfo();
            System.out.printf("  Thành tiền: %,.0f%n", p.calculateFinalPrice());
        }
    }
}