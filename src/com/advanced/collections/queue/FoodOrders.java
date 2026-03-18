package com.advanced.collections.queue;

import java.util.LinkedList;
import java.util.Queue;

public class FoodOrders {
    public static void main(String[] args) {
        Queue<String> orders = new LinkedList<>();
        // for adding elements [add]-(strict) & [offer]-(lenient)
        orders.add("order-132");
        orders.offer("order-134");
        orders.offer("order-135");
        System.out.println("orders: "+orders);

        // for removing elements [remove]-(strict) & [poll]-(lenient)
        orders.remove();
        System.out.println("orders: "+orders);
        orders.poll();
        System.out.println("orders: "+orders);
    }
}
