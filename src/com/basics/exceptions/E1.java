package com.basics.exceptions;

public class E1 {
    public static void main(String[] args) {
        int i,j,k= 0;
        i = 10;
        j=10; // j=0;
        try {
            k = i / j;
            String name = "Java";
            System.out.println(name.charAt(6));
        } catch(ArithmeticException e) {
            System.out.println("we cant divide by zero, u fool!");
            e.printStackTrace(); // to get the details of an exception
        } catch(StringIndexOutOfBoundsException e) {
            System.out.println("The index of string is 00B");
        }
        catch (Exception e) {
            System.out.println("smtg unexpected hpnd");
        } finally {
            System.out.println("This block will always execute");
            System.out.println("no matter wht hpns to the code");
            System.out.println("we use this block for releasing resources");
            System.out.println("all internet, db, files, etc are stored here");
        }
        System.out.println("The value of k is:"+k);
    }
}
