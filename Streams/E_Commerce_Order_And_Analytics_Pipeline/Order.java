import java.util.List;

/*
Tasks (10 Parts)
Complete each task using the Java Stream API (java.util.stream.*):

1.Active High-Value Orders (filter, map, sorted, limit)
Find all orders that are not CANCELLED and have an orderTotal() of 5,000 or more. Sort them by orderTotal() descending, take the top 2, and return a List<String> of their formatted summaries like "ORD-105 (15700.0)".

2.Unique Sold Products (filter, flatMap, map, distinct, sorted)
From non-cancelled orders, extract all OrderItems, map to productName, remove duplicates (distinct()), sort alphabetically, and collect into a List<String>.

3.Total Revenue via reduce (filter, mapToDouble / map, reduce)
Calculate the total revenue across all non-cancelled orders using reduce(...) (write both an identity-based reduce and an optional-returning reduce to see the difference).

4.Average & Summary Stats per Item (flatMap, mapToDouble, DoubleSummaryStatistics / averagingDouble)
Across all items in PAID or SHIPPED orders, compute the average lineTotal() using Collectors.averagingDouble(...) and also inspect count, min, max, and sum via summaryStatistics().

5.Short-Circuit Match Checks (anyMatch, allMatch, noneMatch)
Answer three boolean checks on orders:
    Does any order have a total strictly greater than 15,000? (anyMatch)
    Do all non-cancelled orders have at least 1 item? (allMatch)
    Are there no CANCELLED orders from "USA"? (noneMatch)

6.Distinct Customer Directory String (map, distinct, sorted, Collectors.joining)
Collect unique customer names from all orders, sort them alphabetically, and join them into a single string: "Customers: Aarav, Liam, Maya, Noah, Zara".

7.Group Orders by Country (Collectors.groupingBy)
Group all Order objects by country into a Map<String, List<Order>>.

8.Order Counts & Revenue by Status (Collectors.groupingBy, counting, summingDouble)
    Build a Map<OrderStatus, Long> counting how many orders exist in each status.
    Build a Map<OrderStatus, Double> summing orderTotal() for each status.

9.Partition High-Value vs. Standard Orders (Collectors.partitioningBy)
Partition all orders into two buckets using partitioningBy: true for orders with orderTotal() >= 5000.0, and false otherwise. Inside each partition, map to a List<String> of orderIds using a downstream collector (mapping + toList()).

10.Parallel Stream Order Comparison (parallelStream, forEach vs forEachOrdered)
Run a parallelStream() over orders.stream()...map(Order::orderId):
    Print with .forEach(System.out::println) and observe the non-deterministic order.
    Print with .forEachOrdered(System.out::println) and compare it against a sequential .stream() run. Add a brief comment explaining when parallelStream() helps vs. hurts (e.g., tiny datasets, shared state, or ordered sinks).

Bonus Stretch Challenge (groupingBy + flatMap / reducing)
For each product category (Electronics, Footwear, Home) across non-cancelled orders, find the highest-revenue OrderItem (lineTotal()) using Collectors.groupingBy and Collectors.maxBy(Comparator.comparingDouble(OrderItem::lineTotal)) (or collectingAndThen to unwrap the Optional).

*/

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
        return "%s (%.1f)".formatted(order.orderId(),order.orderTotal());     // i learnt this today
    } ;
// 1st
    List<String> Active_High_Orders = orders.stream()
            .filter(isCancelled.negate().and(highOrderTotal))
            .sorted(Comparator.comparingDouble(Order::orderTotal).reversed())
            .limit(2)
            .map(summary)
            .toList();

    System.out.println("Task 1: " + Active_High_Orders);

// 2nd


    List<String> uniqueSoldProducts = orders.stream()
            .filter(isCancelled.negate())
            .flatMap(order -> order.items().stream())
            .map(OrderItem::productName)
            .distinct()
            .sorted()
            .toList();

    System.out.println("Task 2: " + uniqueSoldProducts);
}