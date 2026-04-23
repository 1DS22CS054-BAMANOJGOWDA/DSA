import java.util.*;
import java.util.stream.*;
public class StreamsDemo {

    public static void notifyCustomer(String name) {
        System.out.println("Notify customer: " + name);
    }

    public static void main(String[] args) {

        List<Order> orders = Arrays.asList(
            new Order(1L, "Alice", 1500.0, "COMPLETED", "Electronics"),
            new Order(2L, "Bob",   450.0,  "PENDING",   "Books"),
            new Order(3L, "Alice", 3200.0, "COMPLETED", "Electronics"),
            new Order(4L, "Carol", 890.0,  "CANCELLED", "Clothing"),
            new Order(5L, "Bob",   2100.0, "COMPLETED", "Electronics"),
            new Order(6L, "Carol", 670.0,  "COMPLETED", "Books")
        );

        // 🔹 FILTER + COLLECT
        List<Order> completed = orders.stream()
                .filter(o -> "COMPLETED".equals(o.getStatus()))
                .collect(Collectors.toList());

        System.out.println("Completed Orders:");
        completed.forEach(System.out::println);

        // 🔹 MAP
        List<String> customers = orders.stream()
                .map(Order::getCustomerName)
                .distinct()
                .collect(Collectors.toList());

        System.out.println("\nUnique Customers: " + customers);

        // 🔹 SORT
        List<Order> sorted = orders.stream()
                .sorted(Comparator.comparingDouble(Order::getAmount).reversed())
                .collect(Collectors.toList());

        System.out.println("\nSorted by Amount:");
        sorted.forEach(System.out::println);

        // 🔹 REDUCE (TOTAL REVENUE)
        double total = orders.stream()
                .filter(o -> "COMPLETED".equals(o.getStatus()))
                .mapToDouble(Order::getAmount)
                .sum();

        System.out.println("\nTotal Revenue: " + total);

        // 🔹 COUNT
        long count = orders.stream()
                .filter(o -> "COMPLETED".equals(o.getStatus()))
                .count();

        System.out.println("Completed Count: " + count);

        // 🔹 ANY MATCH
        boolean hasPending = orders.stream()
                .anyMatch(o -> "PENDING".equals(o.getStatus()));

        System.out.println("Has Pending Orders: " + hasPending);

        // 🔹 FOR EACH
        System.out.println("\nNotify Pending Customers:");
        orders.stream()
                .filter(o -> "PENDING".equals(o.getStatus()))
                .forEach(o -> notifyCustomer(o.getCustomerName()));

        // 🔹 STATISTICS
        DoubleSummaryStatistics stats = orders.stream()
                .mapToDouble(Order::getAmount)
                .summaryStatistics();

        System.out.println("\nStatistics:");
        System.out.println("Count: " + stats.getCount());
        System.out.println("Sum: " + stats.getSum());
        System.out.println("Average: " + stats.getAverage());
        System.out.println("Min: " + stats.getMin());
        System.out.println("Max: " + stats.getMax());
    }
}
class Order {
    private Long id;
    private String customerName;
    private double amount;
    private String status;
    private String category;

    public Order(Long id, String customerName, double amount, String status, String category) {
        this.id = id;
        this.customerName = customerName;
        this.amount = amount;
        this.status = status;
        this.category = category;
    }

    public Long getId() { return id; }
    public String getCustomerName() { return customerName; }
    public double getAmount() { return amount; }
    public String getStatus() { return status; }
    public String getCategory() { return category; }

    public void applyDiscount(double percentage) {
        this.amount = this.amount - (this.amount * percentage);
    }

    @Override
    public String toString() {
        return id + " - " + customerName + " - " + amount + " - " + status + " - " + category;
    }
}

