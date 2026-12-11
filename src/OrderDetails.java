class OrderDetails {

    int orderId;
    String customerName;
    String itemName;
    int quantity;
    double price;

    
    OrderDetails(int orderId, String customerName, String itemName,
                 int quantity, double price) {

        this.orderId = orderId;
        this.customerName = customerName;
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = price;
    }

   
    OrderDetails(String itemName, double price) {
        this(0, "Guest", itemName, 1, price);
    }

    
    double calculateTotal() {
        return quantity * price;
    }

    // Display order details
    void display() {
        System.out.println("Order ID      : " + orderId);
        System.out.println("Customer Name : " + customerName);
        System.out.println("Item Name     : " + itemName);
        System.out.println("Quantity      : " + quantity);
        System.out.println("Price         : Rs. " + price);
        System.out.println("Total Cost    : Rs. " + calculateTotal());
        System.out.println("-----------------------------");
    }

    public static void main(String[] args) {

        
        OrderDetails o1 = new OrderDetails(
            1001, "Harshan", "Laptop", 2, 55000
        );

        // Object using quick-order constructor
        OrderDetails o2 = new OrderDetails(
            "Wireless Mouse", 1200
        );

        // Display both orders
        System.out.println("Detailed Order:");
        o1.display();

        System.out.println("Quick Order:");
        o2.display();
    }
}