package com.basics.exceptions;

public class E4 {
    static void withdraw(int tb, int amt) {
        final int mb = 2000;
        if (tb-amt < mb) { // 6000-3000 = 3000(safe) bcoz 3000 isn't less than 2000
            throw new RuntimeException("Minimum balance of 2000 should be maintained."); // exception case
        }
        System.out.println("withdrawal successful");
        System.out.println("remaining balance:"+(tb-amt));
    }
    public static void main(String[] args) {
        withdraw(6000, 3000);
        withdraw(6000,5000);
    }
}
