package com.advanced.collections.maps;

import java.util.Hashtable;

public class HashTable1 {
    public static void main(String[] args) {
        Hashtable<Integer, String> ht = new Hashtable<>();
        ht.put(106 ,"Manish");
        ht.put(117 ,"Shashank");
        ht.put(128,"Punith");
        ht.put(102 ,"Shankar");
        ht.put(100,"Vijay");
        ht.put(99,"Surya");
        ht.put(98,"Sheethal");
        System.out.println(ht.getOrDefault(99,"Not found"));
        System.out.println(ht.getOrDefault(97,"Not found"));
        ht.putIfAbsent(90, "Akash"); // it updates, if the value is not present.
        System.out.println("updated table: "+ht);
        ht.putIfAbsent(102, "shankar"); // it won't update if already present.
        System.out.println("updated table: "+ht);
    }
}
