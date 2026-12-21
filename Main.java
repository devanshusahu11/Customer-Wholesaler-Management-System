public class Main {

    public static void main(String[] args) {

        Factory factory = new Factory();

        factory.addProduct(new Product("Laptop",50000,10));
        factory.addProduct(new Product("Mouse",500,100));
        factory.addProduct(new Product("Keyboard",1200,50));
        factory.addProduct(new Product("Monitor",12000,20));

        factory.displayProducts();

        Wholesaler wholesaler = new Wholesaler("ABC Traders");

        System.out.println("\n====== WHOLESALER BUYING FROM FACTORY ======");

        wholesaler.buyFromFactory(factory.getProducts());

        System.out.println("\nFactory Stock After Selling");

        factory.displayProducts();

        System.out.println("\nWholesaler Stock");

        wholesaler.displayStock();

        Customer customer = new Customer("Rahul","9876543210");

        System.out.println("\n====== CUSTOMER BUYING FROM WHOLESALER ======");

        customer.buyFromWholesaler(wholesaler.getStock());

        System.out.println("\nRemaining Wholesaler Stock");

        wholesaler.displayStock();
    }
}