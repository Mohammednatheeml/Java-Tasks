package collectiontask1;

public class Order {
    int orderId;
    int customerId;
    String productName;
    double price;
    int priority;
    String status;

    Order(int orderId, int customerId, String productName,
          double price, int priority, String status) {

        this.orderId = orderId;
        this.customerId = customerId;
        this.productName = productName;
        this.price = price;
        this.priority = priority;
        this.status = status;
    }

    public String toString() {
        return "Order ID: " + orderId +
               ", Customer ID: " + customerId +
               ", Product: " + productName +
               ", Price: " + price +
               ", Priority: " + priority +
               ", Status: " + status;
    }
}
