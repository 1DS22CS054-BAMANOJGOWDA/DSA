import java.util.*;

// ──────────────────────────────────────────
// MODEL CLASSES
// ──────────────────────────────────────────
class OrderItem {
    private double price;
    private int quantity;

    public OrderItem(double price, int quantity) {
        this.price = price;
        this.quantity = quantity;
    }

    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
}

class Order {
    private int id;
    private List<OrderItem> items;
    private double total;
    private String customerName;

    public Order(int id, String customerName, List<OrderItem> items) {
        this.id = id;
        this.customerName = customerName;
        this.items = items;
    }

    public int getId() { return id; }
    public List<OrderItem> getItems() { return items; }
    public String getCustomerName() { return customerName; }
    public double getTotal() { return total; }

    public void setTotal(double total) {
        this.total = total;
    }
}

// ──────────────────────────────────────────
// SRP CLASSES
// ──────────────────────────────────────────

// 1. Validation
class OrderValidator {
    public void validate(Order order) {
        if (order == null || order.getItems().isEmpty()) {
            throw new RuntimeException("Invalid Order");
        }
    }
}

// 2. Pricing
class OrderPricingCalculator {
    public double calculateTotal(Order order) {
        return order.getItems().stream()
                .mapToDouble(i -> i.getPrice() * i.getQuantity())
                .sum();
    }
}

// 3. Repository (Mock DB)
class OrderRepository {
    public void save(Order order) {
        System.out.println("Saving order to DB: " + order.getId());
    }
}

// 4. Notification
class NotificationService {
    public void send(Order order) {
        System.out.println("Email sent to " + order.getCustomerName());
    }
}

// 5. Invoice
class InvoiceService {
    public void generate(Order order) {
        System.out.println("Invoice generated for order: " + order.getId());
    }
}

// ──────────────────────────────────────────
// MAIN SERVICE (Orchestrator)
// ──────────────────────────────────────────
class OrderService {
    private OrderValidator validator = new OrderValidator();
    private OrderPricingCalculator calculator = new OrderPricingCalculator();
    private OrderRepository repository = new OrderRepository();
    private NotificationService notification = new NotificationService();
    private InvoiceService invoice = new InvoiceService();

    public void processOrder(Order order) {
        validator.validate(order);

        double total = calculator.calculateTotal(order);
        order.setTotal(total);

        repository.save(order);
        notification.send(order);
        invoice.generate(order);

        System.out.println("Order processed. Total: " + order.getTotal());
    }
}

// ──────────────────────────────────────────
// MAIN CLASS
// ──────────────────────────────────────────
public class SRPDemo {
    public static void main(String[] args) {

        List<OrderItem> items = Arrays.asList(
            new OrderItem(100, 2),
            new OrderItem(200, 1)
        );

        Order order = new Order(1, "Manoj", items);

        OrderService service = new OrderService();
        service.processOrder(order);
    }
}
