import java.util.ArrayList;
import java.util.Scanner;

public class Customer {

    private String name;
    private String phone;

    public Customer(String name,String phone){
        this.name=name;
        this.phone=phone;
    }

    public void buyFromWholesaler(ArrayList<Product> stock){

        Scanner sc=new Scanner(System.in);

        double total=0;

        while(true){

            System.out.println("\nProducts Available");

            for(Product p:stock){
                p.display();
            }

            System.out.print("\nEnter Product Name : ");
            String product=sc.nextLine();

            boolean found=false;

            for(Product p:stock){

                if(p.getName().equalsIgnoreCase(product)){

                    found=true;

                    System.out.print("Quantity : ");
                    int qty=sc.nextInt();
                    sc.nextLine();

                    if(qty<=p.getQuantity()){

                        p.setQuantity(p.getQuantity()-qty);

                        total+=qty*p.getPrice();

                        System.out.println("Purchased Successfully");

                    }else{

                        System.out.println("Not Enough Stock");
                    }

                }

            }

            if(!found)
                System.out.println("Product Not Found");

            System.out.print("Buy More? (yes/no): ");

            if(sc.nextLine().equalsIgnoreCase("no"))
                break;
        }

        System.out.println("\n=========== CUSTOMER BILL ===========");
        System.out.println("Customer : "+name);
        System.out.println("Phone : "+phone);
        System.out.println("Total Bill : ₹"+total);
    }
}
