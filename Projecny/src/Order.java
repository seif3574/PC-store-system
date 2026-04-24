import java.util.List;

public class Order {

    private String Orderid;
    private List<Component> components;
    private Customer customer;
    private List<Product> products;
    private static double totalPrice;
    private OrderStatus status= OrderStatus.PENDING;


    public Order() {
    }

    public enum OrderStatus {
        PENDING,     // The order has been placed but not yet processed
        PROCESSING,  // The order is being prepared or assembled
        SHIPPED,     // The order has been shipped to the customer
        DELIVERED,   // The order has been delivered to the customer
        RETURNED,    // The order has been returned by the customer
        REFUNDED,    // The order has been refunded
        CANCELLED;   // The order has been cancelled


        @Override
        public String toString() {
            switch (this) {
                case PENDING: return "Pending";
                case PROCESSING: return "Processing";
                case SHIPPED: return "Shipped";
                case DELIVERED: return "Delivered";
                case RETURNED: return "Returned";
                case REFUNDED: return "Refunded";
                case CANCELLED: return "Cancelled";
                default: return super.toString();
            }
        }
    }


    public Order(String id, Customer customer, List<Product> products, double totalPrice) {
        this.Orderid = id;
        this.customer = customer;
        this.products = products;
        this.components = null; // Unused field, set to null for clarity
        this.totalPrice = totalPrice;
        this.status = OrderStatus.PENDING;

    }


    public String getOrderid() {
        return Orderid;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<Product> getProducts() {
        return products;
    }

    public static double getTotalPrice() {
        return totalPrice;
    }

    public OrderStatus getOrderStatus() {
        return status;
    }

    public void setOrderid(String orderid) {
        this.Orderid = orderid;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public static void setTotalPrice(double totalPrice) {
        Order.totalPrice = totalPrice;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.status = orderStatus;
    }

//calculating total price
    public double calculateTotal() {

        double total=0;
        for (Product product : products) {
            total = total + product.getPrice();

        }
        totalPrice=total;
        return total;

    }

    // Update order status with validation logic
    public void updateStatus(OrderStatus newStatus) {
        // Prevent moving back to earlier statuses
        if (this.status.ordinal() > newStatus.ordinal()) {
            throw new IllegalArgumentException("Cannot revert to an earlier status.");
        }
        this.status = newStatus;
    }

    public void ApplyDiscount(double discountpercentage){

        if(discountpercentage<0||discountpercentage>100)
            System.out.println("invalid discount");
        else{
            totalPrice*= (1 - discountpercentage / 100);

        }
    }
       int points= (int)Customer.pointssystem(totalPrice);

    // toString method
    @Override
    public String toString() {
        StringBuilder details = new StringBuilder();
        details.append("Order ID: ").append(this.Orderid)
                .append("\nComponents:\n");
        for (Component component : components) {
            details.append("- ").append(component).append("\n");
        }
        details.append("Total Price: $").append(totalPrice)
                .append("\nOrder Status: ").append(status)
                .append("\nPoints:").append(points);
        return details.toString();
    }

}