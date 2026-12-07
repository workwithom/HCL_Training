import java.util.List;

enum OrderStatus {
    PENDING, PAID, SHIPPED, CANCELLED
}

record OrderItem(String productName, String category, int quantity, double unitPrice) {
    double lineTotal() {
        return quantity * unitPrice;
    }
}

record Order(
        String orderId,
        String customerName,
        String country,
        OrderStatus status,
        List<OrderItem> items
) {
    double orderTotal() {
        return items.stream()
                .mapToDouble(OrderItem::lineTotal)
                .sum();
    }
}
List<Order> orders = List.of(
        new Order("ORD-101", "Aarav", "India", OrderStatus.PAID, List.of(
                new OrderItem("Mechanical Keyboard", "Electronics", 1, 4500.0),
                new OrderItem("USB-C Hub", "Electronics", 2, 1500.0)
        )),
        new Order("ORD-102", "Maya", "USA", OrderStatus.SHIPPED, List.of(
                new OrderItem("Running Shoes", "Footwear", 1, 6200.0),
                new OrderItem("Crew Socks", "Footwear", 3, 400.0)
        )),
        new Order("ORD-103", "Aarav", "India", OrderStatus.CANCELLED, List.of(
                new OrderItem("Desk Lamp", "Home", 1, 1800.0)
        )),
        new Order("ORD-104", "Liam", "UK", OrderStatus.PAID, List.of(
                new OrderItem("Wireless Mouse", "Electronics", 2, 1200.0),
                new OrderItem("Coffee Mug", "Home", 2, 600.0)
        )),
        new Order("ORD-105", "Zara", "India", OrderStatus.SHIPPED, List.of(
                new OrderItem("Noise-Canceling Headphones", "Electronics", 1, 9500.0),
                new OrderItem("Running Shoes", "Footwear", 1, 6200.0)
        )),
        new Order("ORD-106", "Noah", "USA", OrderStatus.PENDING, List.of(
                new OrderItem("Desk Lamp", "Home", 2, 1800.0)
        ))
);

void main() {
    Predicate<Order> isCancelled = Order -> Order.status == OrderStatus.CANCELLED ;
    Predicate<Order> highOrderTotal = Order -> Order.orderTotal() >= 5000 ;
    Function<Order,String> summary = order -> {
        return "%s (%.1f)".formatted(order.orderId(),order.orderTotal());
    } ;
    List<String> Active_High_Orders = orders.stream()
            .filter(isCancelled.negate().and(highOrderTotal))
            .sorted(Comparator.comparingDouble(Order::orderTotal).reversed())
            .limit(2)
            .map(summary)
            .toList();


    System.out.println("Task 1: " + Active_High_Orders);
}