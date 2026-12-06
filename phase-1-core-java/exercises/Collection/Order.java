package Collection;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Order {

    public static void main(String[] args) {
        //Create a LinkedHashSet<String> and add "Zebra", "Apple", "Mango" in that order.
        // Print it.
        // Now create a TreeSet<String> with the same three values.
        // Print it.
        // Compare the outputs — one preserves your order, one sorts alphabetically.

        Set<String> orders = new LinkedHashSet<>();
        orders.add("Zebra");
        orders.add("Apple");
        orders.add("Mango");
        // Print it.
        System.out.println(orders);

        Set<String> shortOrders = new TreeSet<>();
        shortOrders.add("Zebra");
        shortOrders.add("Apple");
        shortOrders.add("Mango");
        System.out.println(shortOrders);
    }
}
