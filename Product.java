import java.util.Scanner;

public class Product {
    int id;
    String name;
    double price;
    public Product(int id,String name,double price){
        this.id=id;
        this.name=name;
        this.price=price;
    }
    public void afficheProduct(){
        System.out.println("id:" +id);
        System.out.println("name:" +name);
        System.out.println("price:" +price+ "DH" );

    }
    public static void main(String[] args) {
        Product product=new Product(101, "Laptop", 8500.0);
        product.afficheProduct();
    }
}
