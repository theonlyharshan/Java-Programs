class Product {
    private int productId;
    private String productName;
    private double unitPrice;
    private int quantityInStock;

    // Constructor
    Product(int productId, String productName,
            double unitPrice, int quantityInStock) {

        this.productId = productId;
        this.productName = productName;
        this.unitPrice = unitPrice;

        if (quantityInStock >= 0) {
            this.quantityInStock = quantityInStock;
        } else {
            this.quantityInStock = 0;
        }
    }

    // Getters
    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantityInStock() {
        return quantityInStock;
    }

    // Setter
    public void setQuantityInStock(int quantity) {
        if (quantity >= 0) {
            quantityInStock = quantity;
        } else {
            System.out.println("Stock cannot be negative.");
        }
    }

    // Add new stock
    public void addStock(int quantity) {
        if (quantity > 0) {
            quantityInStock += quantity;
        } else {
            System.out.println("Invalid stock quantity.");
        }
    }
}

public class retail {
    public static void main(String[] args) {

        Product p = new Product(
            101,
            "Laptop",
            50000,
            10
        );

        System.out.println("Product ID: " + p.getProductId());
        System.out.println("Product Name: " + p.getProductName());
        System.out.println("Unit Price: " + p.getUnitPrice());
        System.out.println("Stock: " + p.getQuantityInStock());

        p.addStock(5);

        System.out.println("\nAfter Receiving Stock:");
        System.out.println("Stock: " + p.getQuantityInStock());

        p.setQuantityInStock(-5);
    }
}