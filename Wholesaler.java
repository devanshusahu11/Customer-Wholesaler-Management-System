import java.util.*;
public class Wholesaler {
    private String name;
    private ArrayList<Product> stock = new ArrayList<>();

    public Wholesaler(String name) {
        this.name = name;
    }

    public void buyFromFactory(ArrayList<Product> factoryProducts) {

        Scanner sc = new Scanner(System.in);

        double bill = 0;

        while(true){

            System.out.println("\nProducts Available in Factory");

            for(Product p : factoryProducts){
                p.display();
            }

            System.out.print("\nEnter Product Name : ");
            String product = sc.nextLine();

            boolean found=false;

            for(Product p : factoryProducts){

                if(p.getName().equalsIgnoreCase(product)){

                    found=true;

                    System.out.print("Enter Quantity : ");
                    int qty=sc.nextInt();
                    sc.nextLine();

                    if(qty<=p.getQuantity()){

                        p.setQuantity(p.getQuantity()-qty);

                        stock.add(new Product(p.getName(),p.getPrice(),qty));

                        bill += qty*p.getPrice();

                        System.out.println("Purchased Successfully");

                    }else{
                        System.out.println("Insufficient Stock");
                    }
                }
            }

            if(!found)
                System.out.println("Product Not Found");

            System.out.print("Buy More? (yes/no): ");
            if(sc.nextLine().equalsIgnoreCase("no"))
                break;
        }

        System.out.println("\nWholesaler Purchase Bill : ₹"+bill);
    }

    public ArrayList<Product> getStock(){
        return stock;
    }

    public void displayStock(){

        System.out.println("\n===== Wholesaler Stock =====");

        for(Product p:stock){
            p.display();
        }
    }
}
