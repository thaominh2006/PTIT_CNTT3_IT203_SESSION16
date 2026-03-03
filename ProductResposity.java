import java.util.*;
import java.util.HashMap;

public class ProductResposity implements IRepository<Product>{
    private List<Product> productList = new ArrayList<>();
    private Map<String, Product> productMap = new HashMap<>();

    @Override
    public boolean add(Product item) {
        if (item == null || item.getId() == null){
            return false;
        }
        if (productMap.containsKey(item.getId())) {
            return false;
        }

        productList.add(item);
        productMap.put(item.getId(), item);
        return true;
    }

    @Override
    public boolean removeById(String id) {
        if (id == null) {
            return false;
        }
        Product p = productMap.remove(id);
        if (p != null) {
            productList.remove(p);
            return true;
        }
        return false;
    }

    @Override
    public Product findById(String id) {
        return (id == null) ? null : productMap.get(id);
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(productList);
    }

    public Map<String, Integer> countByType() {
        Map<String, Integer> stats = new HashMap<>();
        for (Product p : productList) {
            String type = (p instanceof ElectronicProduct) ? "Electronic" : "Food";
            stats.put(type, stats.getOrDefault(type, 0) + 1);
        }
        return stats;
    }

    public void sortByPriceAsc() {
        Collections.sort(productList, new Comparator<Product>() {
            @Override
            public int compare(Product p1, Product p2) {
                return Double.compare(p1.calculateFinalPrice(), p2.calculateFinalPrice());
            }
        });
    }
}
