package com.advanced.collections.lists;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    public static void main(String[] args) {
        List<String> cart = new ArrayList<>();
        cart.add("HP latop");
        cart.add("mouse");
        cart.add("keyboard");
        // if mouse no longer needed
        cart.remove("mouse");  // it is case sensitive // 'M'ouse won't work.
        System.out.println("Latest cart after removal: "+cart);
        cart.set(1, "mechanical keyboard");
        System.out.println("latest cart after update: "+cart);
    }
}
