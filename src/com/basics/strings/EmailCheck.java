package com.basics.strings;

public class EmailCheck {
    public static void main(String[] args) {
        String email1 = "student@gmail.com";
        String email2 = "worker1_edu";
        if (email1.contains("@") && email1.endsWith(".com")) {
            System.out.println("Valid email !");
        } else {
            System.out.println("Invalid email !");
        }
        if (email2.contains("@") && email2.endsWith(".com")) {
            System.out.println("Valid email !");
        } else {
            System.out.println("Invalid email !");
        }
        String USN = "1SG23EE007";
        System.out.println(USN.startsWith("1SG")); // true
        System.out.println(USN.startsWith("SG")); // false
        System.out.println(USN.endsWith("7"));
        System.out.println(USN.contains("23"));
    }
}
