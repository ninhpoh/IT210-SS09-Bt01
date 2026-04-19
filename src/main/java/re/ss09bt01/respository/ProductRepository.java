package re.ss09bt01.respository;

import re.ss09bt01.model.Product;
import java.util.*;

public class ProductRepository {
    private static final Map<String, Product> products = new HashMap<>();

    // Khởi tạo dữ liệu giả lập
    static {
        products.put("p1", new Product("p1", "Laptop", 1000));
        products.put("p2", new Product("p2", "Smartphone", 500));
        products.put("p3", new Product("p3", "Headphone", 100));
    }

    public Product findById(String id) {
        return products.get(id);
    }

    // Lấy tất cả sản phẩm
    public Collection<Product> findAll() {
        return products.values();
    }
}
