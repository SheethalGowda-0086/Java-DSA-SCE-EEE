package com.advanced.collections.maps;

import java.util.ArrayList;
import java.util.Iterator;

public class JavaIterator {
    // remove some values in a list using Iterator
    // the Iterator is an interface in Collections Library in Java
    // it is used to navigate and perform certain operations.
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(1);
        nums.add(11);
        nums.add(8);
        nums.add(12);
        nums.add(15);
        nums.add(2);
        System.out.println("before: "+nums);
        Iterator<Integer> it = nums.iterator();
        while (it.hasNext()) {
            Integer i = it.next();
            // remove the numbers > 10
            if(i>10) {
                it.remove();
            }
        }
        System.out.println("after: "+nums);
    }
}
