package com.advanced.collections.maps;

import java.util.HashMap;
import java.util.Map;

public class LoginSystem {
    public static void main(String[] args) {
        Map<String, String> users = new HashMap<>();
        users.put("admin","@123");
        users.put("user1","pass1");
        users.put("user2","pass2");
        users.put("user3","pass3");
        System.out.println(users);
        users.put("admin", "@456"); // UPDATE
        System.out.println(users);
        // how do you fetch some data, (here password of user3)
        System.out.println(users.get("user3"));
    }
}
