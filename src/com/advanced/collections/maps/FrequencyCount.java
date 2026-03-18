package com.advanced.collections.maps;

import java.util.HashMap;

public class FrequencyCount {
    public static void main(String[] args) {
        int[] arr = {1,2,2,3,1,4,3,5,2};
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : arr) {
            // 1=2times  // 2=2times // 3=2times //4=1time // 5=1time
            map.put(num, map.getOrDefault(num, 0)+1);
        }
        System.out.println(map);
        System.out.println("count of 2: "+map.get(2));
    }
}
