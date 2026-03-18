package com.advanced.collections.maps;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class APILogs {
    public static void main(String[] args) {
        Map<String,String> logs = new LinkedHashMap<>();
        logs.put("20","signup");
        logs.put("15","login");
        logs.put("5","browse in chrome");
        logs.put("40","scroll up & down");
        logs.put("33","logout");
        System.out.println("API logs: "+logs);
    }
}
