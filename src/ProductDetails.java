class ProductDetails {

    int productId;
    String productName;
    String category;
    double price;
    int stockQuantity;

    
    ProductDetails(int productId, String productName, String category,
                   double price, int stockQuantity) {

        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

   
    ProductDetails(int productId, String productName) {
        this(productId, productName, "General", 0.0, 0);
    }

    
    void display() {
        System.out.println("Product ID     : " + productId);
        System.out.println("Product Name   : " + productName);
        System.out.println("Category       : " + category);
        System.out.println("Price          : Rs. " + price);
        System.out.println("Stock Quantity : " + stockQuantity);
        
    }

    public static void main(String[] args) {

        // Object using full constructor
        ProductDetails p1 = new ProductDetails(
            101, "Laptop", "Electronics", 55000, 10
        );

        // Object using short constructor
        ProductDetails p2 = new ProductDetails(
            102, "Keyboard"
        );

        System.out.println("Product 1:");
        p1.display();

        System.out.println("Product 2:");
        p2.display();
    }
}