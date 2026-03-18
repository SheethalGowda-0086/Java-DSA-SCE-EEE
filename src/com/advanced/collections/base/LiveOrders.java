package com.advanced.collections.base;

import java.util.ArrayList;
import java.util.Collection;

public class LiveOrders {
    public static void main(String[] args) {
        Collection<String> liveOrders = new ArrayList<>();
        liveOrders.add("ORD12");
        liveOrders.add("ORD13");
        liveOrders.add("ORD14");
        // check order
        System.out.println("ORD12 Available? Exists? "+liveOrders.contains("ORD12"));
        // check all the orders;
        System.out.println("live orders: "+liveOrders);
        liveOrders.remove("ORD12");
        System.out.println("ORD12 Available? Exists? "+liveOrders.contains("ORD12"));
        System.out.println("live orders: "+liveOrders);
        System.out.println("total live orders: "+liveOrders.size());
        liveOrders.clear();
        System.out.println("current orders: "+liveOrders);
    }
}
