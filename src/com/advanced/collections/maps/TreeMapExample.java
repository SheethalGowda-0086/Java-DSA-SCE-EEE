package com.advanced.collections.maps;

import java.util.Map;
import java.util.TreeMap;

public class TreeMapExample {
    public static void main(String[] args) {
        Map<Integer,String> map = new TreeMap<>();
        map.put(1,"c");
        map.put(3,"a");
        map.put(2,"b");
        map.put(5,"e");
        map.put(4,"d");
        System.out.println(map);
    }
}
