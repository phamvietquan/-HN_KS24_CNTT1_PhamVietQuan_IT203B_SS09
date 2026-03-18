import java.util.ArrayList;
import java.util.List;

class ProductDatabase {
    private static ProductDatabase instance;
    private List<Product> products;

    private ProductDatabase() {
        products = new ArrayList<>();
    }

    public static ProductDatabase getInstance() {
        if (instance == null) {
            instance = new ProductDatabase();
        }
        return instance;
    }

    public boolean isExitId(String id){
        for (Product p : products){
            if(p.getId().equals(id)){
                return true;
            }
        }
        return false;
    }
    public void addProduct(Product p) {
        products.add(p);
    }

    public void displayAll() {
        if (products.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }
        for (Product p : products) {
            p.displayInfo();
        }
    }

    public void deleteProduct(String id) {
        products.removeIf(p -> p.getId().equals(id));
    }

    public void updateProduct(String id, String newName, double newPrice, double newExtra) {
        for (Product p : products) {
            if (p.getId().equals(id)) {
                p.name = newName;
                p.price = newPrice;
                if(p instanceof PhysicalProduct){
                    ((PhysicalProduct)p).setWeight(newExtra);
                } else if (p instanceof DigitalProduct) {
                    ((DigitalProduct)p).setSize(newExtra);
                }
                return;
            }
        }
        System.out.println("Không tìm thấy sản phẩm!");
    }
}