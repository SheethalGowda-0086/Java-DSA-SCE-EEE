package com.advanced.collections.maps;

import java.util.Hashtable;
import java.util.Map;

public class HashTableDemo {
    public static void main(String[] args) {
        Hashtable<Integer, String> ht = new Hashtable<>();
        ht.put(106 ,"Manish");
        ht.put(117 ,"Shashank");
        ht.put(128,"Punith");
        ht.put(102 ,"Shankar");
        ht.put(100,"Vijay");
        ht.put(99,"Surya");
        ht.put(98,"Sheethal");
//        System.out.println(ht);
        for (Map.Entry<Integer, String> entry : ht.entrySet()) {
            System.out.println(entry.getKey()+"<->"+entry.getValue());
        }
    }
}
