public class Product {
    public String name;
    public double price;
    public int stock;

    public static double taxRate = 0.18;

    public Product(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public boolean checkStock() {
        return stock > 0;
    }

    public double calculatePriceWithTax() {
        return price * (1 + taxRate);
    }

    public void displayInfo() {
        System.out.println("Product name: " + name);
        System.out.println("Price: $" + price);
        System.out.println("Stock: " + stock);
    }

    
}
