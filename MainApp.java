

import java.util.ArrayList;
import java.util.Scanner;

/* PRODUCT CLASS */
class Product
{
    private String productId;
    private String productName;
    private double price;
    private int quantity;

    public Product(String productId, String productName, double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    /* Getters */
    public String getProductId()
    { return productId; }

    public String getProductName()
    { return productName; }

    public double getPrice()
    { return price; }

    public int getQuantity()
    { return quantity; }


    /* Setters  */
    public void setProductId(String productId)
    { this.productId = productId; }

    public void setProductName(String productName)
    { this.productName = productName; }

    public void setPrice(double price)
    { this.price = price; }

    public void setQuantity(int quantity)
    { this.quantity = quantity; }


     /* Display Information  */
    public void displayProductInfo()
    {
        System.out.println("ID: " + productId);
        System.out.println("Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
    }
}


   /* PERISHABLE PRODUCT CLASS */

class PerishableProduct extends Product
{
    private String expiryDate;

    public PerishableProduct(String productId, String productName, double price, int quantity, String expiryDate)
    {
        super(productId, productName, price, quantity);
        this.expiryDate = expiryDate;
    }

    /* Getter */
    public String getExpiryDate()
    { return expiryDate; }

    /* Setter */
    public void setExpiryDate(String expiryDate)
    { this.expiryDate = expiryDate; }

    /* Method Overriding */
    public void displayProductInfo()
    {
        super.displayProductInfo();
        System.out.println("Expiry Date: " + expiryDate);
    }
}


  /* INVENTORY MANAGER CLASS */

class InventoryManager
{
    ArrayList<Product> products = new ArrayList<>();

    /* Method For Adding 5 Items */
    void addInitialProducts()
    {
        products.add(new Product("01", "Water", 1.00, 50));
        products.add(new PerishableProduct("02", "Biscuit", 3.00, 30, "15/11/2025"));
        products.add(new Product("03", "Chocolate", 3.00, 45));
        products.add(new PerishableProduct("04", "Ice Cream", 1.50, 29, "10/11/2025"));
        products.add(new Product("05", "Gummy Bears", 2.50, 45));
    }



    /* Add new product */
    void addProduct(Product p)
    {
        products.add(p);
        System.out.println("Product added successfully!");
    }



    /* View all products */
    void viewAllProducts()
    {
        if (products.isEmpty())
        {
            System.out.println("No products in inventory.");
        }

        else
        {
            System.out.println("\nProduct List:");
            for (int i = 0; i < products.size(); i++)
            {
            Product p = products.get(i);
            p.displayProductInfo();
            }
        }
    }



    /* Search product by ID  */
    void searchProduct(String id)
    {
        boolean found = false;
        for (int i = 0; i < products.size(); i++)
        {
            Product p = products.get(i);
            if (p.getProductId().equals(id))
            {
                System.out.println("\nProduct Found:");
                p.displayProductInfo();
                found = true;
                break;
            }
        }

        if (!found)
        {
            System.out.println("Product not found!");
        }

    }



    /* Update product */
    void updateProduct(String id, double newPrice, int newQuantity)
    {
       boolean found = false;

       for (int i = 0; i < products.size(); i++)
       {
            Product p = products.get(i);
            if (p.getProductId().equals(id))
            {
                p.setPrice(newPrice);
                p.setQuantity(newQuantity);
                System.out.println("Product updated successfully!");
                found = true;
                break;
            }
        }

        if (!found)
        {
               System.out.println("Product not found!");
        }

    }

    /* Delete product */
    void deleteProduct(String id)
    {
        boolean found = false;

        for (int i = 0; i < products.size(); i++)
        {
            Product p = products.get(i);
            if (p.getProductId().equals(id))
            {
                products.remove(i);
                System.out.println("Product deleted successfully!");
                found = true;
                break;
            }
        }

        if (!found)
        {
            System.out.println("Product not found!");
        }

    }

}
/* MAIN APP CLASS */
public class MainApp
{
    public static void main(String[] args)
    {
        Scanner s = new Scanner(System.in);
        InventoryManager manager = new InventoryManager();


        manager.addInitialProducts();

        int choice = 0;

        while (choice != 6)
        {
            System.out.println("\n INVENTORY MANAGEMENT SYSTEM ");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Search Product");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = s.nextInt();

            
                switch (choice)
            {
                case 1:
                    System.out.print("Enter Product ID: ");
                    String id = s.next();
                    System.out.print("Enter Product Name: ");
                    String name = s.next();
                    System.out.print("Enter Price: ");
                    double price = s.nextDouble();
                    System.out.print("Enter Quantity: ");
                    int qty = s.nextInt();
                    System.out.print("Is this perishable? (y/n): ");
                    String ans = s.next();

                    if (ans.equalsIgnoreCase("y"))
                    {
                        System.out.print("Enter Expiry Date (DD/MM/YYYY): ");
                        String expiry = s.next();
                        manager.addProduct(new PerishableProduct(id, name, price, qty, expiry));
                    }
                    else
                    {
                        manager.addProduct(new Product(id, name, price, qty));
                    }
                    break;

                case 2:
                    manager.viewAllProducts();
                    break;

                case 3:
                    System.out.print("Enter Product ID to update: ");
                    id = s.next();
                    System.out.print("Enter new price: ");
                    double newPrice = s.nextDouble();
                    System.out.print("Enter new quantity: ");
                    int newQty = s.nextInt();
                    manager.updateProduct(id, newPrice, newQty);
                    break;

                case 4:
                    System.out.print("Enter Product ID to delete: ");
                    id = s.next();
                    manager.deleteProduct(id);
                    break;

                case 5:
                    System.out.print("Enter Product ID to search: ");
                    id = s.next();
                    manager.searchProduct(id);
                    break;

                case 6:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice! Please enter a number between 1 and 6.");
                    break;
                
            }
        }
    }
}

                
