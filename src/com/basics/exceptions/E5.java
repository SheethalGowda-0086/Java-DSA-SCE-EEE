package com.basics.exceptions;

import java.io.IOException;

public class E5 {
    static void readFile() throws IOException { // ducking-pass on the info to someone else
        throw new IOException("tryin to read the file");
    }

    public static void main(String[] args) {
        try {
            function_a();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
    static void function_a() throws IOException{
        function_b();
    }
    static void function_b() throws IOException{
        readFile();
    }
}
/*
👉 for checked exception we always use try-catch block or throws.
👉 the 'throws' keyword doesn't handle the exception.
👉 it only passes on the info to the calling method.
👉 the calling method has to handle the exceptions.
👉 the throws keyword is used in the "method signature".
👉 the process of passing on the info is called "DUCKING";
 */