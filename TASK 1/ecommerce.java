import java.time.*;
import java.util.*;

abstract class product 
{
    private String productId;
    private String name;
    private double price;

    public product(String productId, String name, double price) 
    {
        this.productId=productId;
        this.name=name;
        this.price=price;
    }

    // Encapsulation: Getters & Setters
    public String getProductId() 
    { 
        return productId; 
    }

    public void setProductId(String productId) 
    { 
        this.productId=productId; 
    }

    public String getName() 
    { 
        return name; 
    }

    public void setName(String name) 
    { 
        this.name=name; 
    }

    public double getPrice() 
    { 
        return price; 
    }

    public void setPrice(double price) 
    { 
        this.price=price; 
    }

    public abstract double calculateDiscount();

    public double getFinalPrice() 
    {
        return price-calculateDiscount();
    }

    @Override
    public String toString() {
        return name+" | Price: "+price+" | Final: "+getFinalPrice();
    }
}

//Electronics 

class Electronics extends product 
{
    private int warrantyPeriod;

    public Electronics(String productId, String name, double price, int warrantyPeriod) 
    {
        super(productId, name, price);
        this.warrantyPeriod=warrantyPeriod;
    }

    public int getWarrantyPeriod() 
    { 
        return warrantyPeriod; 
    }


    public void setWarrantyPeriod(int warrantyPeriod) 
    { 
        this.warrantyPeriod=warrantyPeriod; 
    }

    @Override
    public double calculateDiscount() 
    {
        return (getPrice()>50000)?getPrice()*0.10:getPrice()*0.05;
    }
}


class Clothing extends product                                  
{
    private String size;

    public Clothing(String productId, String name, double price, String size) 
    {
        super(productId, name, price);
        this.size=size;
    }

    public String getSize() 
    { 
        return size; 
    }

    public void setSize(String size) 
    { 
        this.size=size; 
    }

    @Override
    public double calculateDiscount() 
    {
        return getPrice()*0.20;
    }
}


class Grocery extends product 
{
    private LocalDate expiryDate;

    public Grocery(String productId, String name, double price, LocalDate expiryDate) 
    {
        super(productId, name, price);
        this.expiryDate=expiryDate;
    }

    public LocalDate getExpiryDate() 
    { 
        return expiryDate; 
    }

    public void setExpiryDate(LocalDate expiryDate) 
    { 
        this.expiryDate=expiryDate; 
    }

    @Override
    public double calculateDiscount() 
    {
    LocalDate today=LocalDate.now();

    //Calculate difference using Period
    int daysLeft=expiryDate.getDayOfYear()-today.getDayOfYear();

    //If expiry goes into next year, adjust manually
    if(daysLeft<0) 
    {
        daysLeft+=today.lengthOfYear();
    }

    return (daysLeft<=7)?getPrice()*0.30:getPrice()*0.10;
    }

}

public class ecommerce {
    public static void main(String[] args) {

        List<product>cart=new ArrayList<>();

        // Adding 10 products
        cart.add(new Electronics("E01", "Laptop", 65000, 2));
        cart.add(new Electronics("E02", "Smartphone", 30000, 1));
        cart.add(new Electronics("E03", "TV", 52000, 3));

        cart.add(new Clothing("C01", "T-Shirt", 800, "M"));
        cart.add(new Clothing("C02", "Jeans", 1500, "L"));
        cart.add(new Clothing("C03", "Jacket", 4000, "XL"));

        cart.add(new Grocery("G01", "Milk", 45, LocalDate.now().plusDays(3)));
        cart.add(new Grocery("G02", "Rice", 1200, LocalDate.now().plusDays(20)));
        cart.add(new Grocery("G03", "Bread", 50, LocalDate.now().plusDays(1)));
        cart.add(new Grocery("G04", "Chocolate", 200, LocalDate.now().plusDays(15)));

        // Total price after discount
        double total=0;
        for (product p:cart) 
        {
            total+=p.getFinalPrice();
        }

        // Sorting by final price
        cart.sort(Comparator.comparingDouble(product::getFinalPrice));

        // Output Display
        System.out.println("=== Products Sorted by Final Price ===");
        for (product p:cart) {
            System.out.println(p.getName()+" | Final Price: "+p.getFinalPrice());
        }

        System.out.println("\nTotal Price After Discount: " + total);
        System.out.println("======================================");
    }
}
