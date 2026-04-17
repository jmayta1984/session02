
public class App {

    public static void main(String[] args) throws Exception {
        Product product = new Product("Laptop", 999.99, 10  );

        product.displayInfo();

        System.out.println("Tax rate: " + Product.taxRate);

        System.out.println("Price with tax: $" + product.calculatePriceWithTax());

    }
}
