import java.util.*;

public class ProductRepository implements IRepository<Product> {

    private final ArrayList<Product> list = new ArrayList<>();
    private final HashMap<String, Product> mapById = new HashMap<>();

    @Override
    public boolean add(Product item) {
        if (item == null) return false;
        String id = item.getId();
        if (id == null) return false;

        if (mapById.containsKey(id)) {

            return false;
        }

        list.add(item);
        mapById.put(id, item);
        return true;
    }

    @Override
    public boolean removeById(String id) {
        if (id == null || id.trim().isEmpty()) return false;
        String key = id.trim();

        Product p = mapById.remove(key);
        if (p == null) return false;


        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equals(key)) {
                list.remove(i);
                break;
            }
        }
        return true;
    }

    @Override
    public Product findById(String id) {
        if (id == null || id.trim().isEmpty()) return null;
        return mapById.get(id.trim());
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(list); // trả bản sao để an toàn
    }

    public void sortByBasePriceAsc() {
        list.sort(Comparator.comparingDouble(Product::getPrice));
    }

    public Map<String, Integer> countByType() {
        Map<String, Integer> result = new LinkedHashMap<>();
        result.put("Electronic", 0);
        result.put("Food", 0);

        for (Product p : list) {
            if (p instanceof ElectronicProduct) {
                result.put("Electronic", result.get("Electronic") + 1);
            } else if (p instanceof FoodProduct) {
                result.put("Food", result.get("Food") + 1);
            } else {
                String key = p.getClass().getSimpleName();
                result.put(key, result.getOrDefault(key, 0) + 1);
            }
        }
        return result;
    }
}