package com.advanced.collections.sets;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class RemoveDupilcatesFromArray {
    public static void main(String[] args) {
        int[] arr = {1,2,2,3,4,3,2,4,5,6};
        System.out.println(Arrays.toString(arr));
        Set<Integer> uniqueelements = new HashSet<>();
        for (int x :arr) {
            uniqueelements.add(x);
        }
        System.out.println("unique elements: "+uniqueelements);
        Set<Integer> nonDuplicates = new HashSet<>();
        nonDuplicates.addAll(Arrays.asList(1,2,3,3,2,3,4,5,4,5,6));
        System.out.println();
    }
}
