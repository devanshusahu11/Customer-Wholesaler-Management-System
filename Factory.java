import java.util.*;
public class Factory {
    private ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product p) {
        products.add(p);
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    public void displayProducts() {

        System.out.println("\n===== Factory Stock =====");

        for(Product p : products) {
            p.display();
        }
    }
}
