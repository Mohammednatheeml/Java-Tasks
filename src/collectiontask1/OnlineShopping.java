package collectiontask1;


import java.util.*;


public class OnlineShopping {

    public static void main(String[] args) {

        // Create order objects
        Order o1 = new Order(1001, 501, "Laptop", 55000, 2, "Pending");
        Order o2 = new Order(1002, 502, "Mobile", 25000, 1, "Pending");
        Order o3 = new Order(1003, 503, "Headphones", 2000, 3, "Pending");
        Order o4 = new Order(1004, 504, "Keyboard", 1500, 2, "Pending");
        Order o5 = new Order(1005, 501, "Mouse", 800, 1, "Cancelled");


        // 1. ArrayList - Store all customer orders
        ArrayList<Order> orders = new ArrayList<>();

        orders.add(o1);
        orders.add(o2);
        orders.add(o3);
        orders.add(o4);
        orders.add(o5);

        System.out.println("===== ARRAYLIST =====");

        for (Order o : orders) {
            System.out.println(o);
        }


        // 2. Deque - Manage pending orders
        Deque<Order> pendingOrders = new ArrayDeque<>();

        pendingOrders.addFirst(o1);
        pendingOrders.addLast(o2);
        pendingOrders.addLast(o3);
        pendingOrders.addLast(o4);

        System.out.println("\n===== DEQUE =====");

        System.out.println("First Order: " + pendingOrders.peekFirst().orderId);
        System.out.println("Last Order: " + pendingOrders.peekLast().orderId);

        pendingOrders.removeFirst();

        System.out.println("After processing first order:");

        for (Order o : pendingOrders) {
            System.out.println(o.orderId);
        }


        // 3. HashMap - Store order ID and order details
        HashMap<Integer, Order> orderMap = new HashMap<>();

        for (Order o : orders) {
            orderMap.put(o.orderId, o);
        }

        System.out.println("\n===== HASHMAP =====");

        for (Map.Entry<Integer, Order> entry : orderMap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }


        // 4. PriorityQueue - Process orders based on priority
        // Lower priority number means higher importance
        PriorityQueue<Order> priorityOrders = new PriorityQueue<>(
                Comparator.comparingInt(o -> o.priority)
        );

        priorityOrders.add(o1);
        priorityOrders.add(o2);
        priorityOrders.add(o3);
        priorityOrders.add(o4);

        System.out.println("\n===== PRIORITY QUEUE =====");

        while (!priorityOrders.isEmpty()) {
            Order o = priorityOrders.poll();

            System.out.println("Order ID: " + o.orderId +
                    ", Priority: " + o.priority);
        }


        // 5. HashSet - Store unique customer IDs
        HashSet<Integer> customerIds = new HashSet<>();

        for (Order o : orders) {
            customerIds.add(o.customerId);
        }

        System.out.println("\n===== HASHSET =====");

        for (int id : customerIds) {
            System.out.println("Customer ID: " + id);
        }

        System.out.println("Unique Customers: " + customerIds.size());


        // 6. Stack - Maintain recently cancelled orders
        Stack<Order> cancelledOrders = new Stack<>();

        cancelledOrders.push(o5);

        // Another cancelled order
        Order o6 = new Order(1006, 505, "Smart Watch", 5000, 2, "Cancelled");

        cancelledOrders.push(o6);

        System.out.println("\n===== STACK =====");

        System.out.println("Recently Cancelled Order:");
        System.out.println(cancelledOrders.peek());

        System.out.println("\nRemoving Latest Cancelled Order:");
        System.out.println(cancelledOrders.pop());


        // 7. TreeSet - Store product IDs in sorted order
        TreeSet<Integer> productIds = new TreeSet<>();

        productIds.add(205);
        productIds.add(202);
        productIds.add(204);
        productIds.add(201);
        productIds.add(203);

        System.out.println("\n===== TREESET =====");

        System.out.println("Sorted Product IDs: " + productIds);


        // 8. TreeMap - Store orders sorted by order ID
        TreeMap<Integer, Order> sortedOrders = new TreeMap<>();

        for (Order o : orders) {
            sortedOrders.put(o.orderId, o);
        }

        System.out.println("\n===== TREEMAP =====");

        for (Map.Entry<Integer, Order> entry : sortedOrders.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}

