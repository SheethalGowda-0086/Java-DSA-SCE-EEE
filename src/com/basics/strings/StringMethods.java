package com.basics.strings;

public class StringMethods {
    public static void main(String[] args) {
        String str = "Tripillar solutions";
        System.out.println("length = " + str.length());
        System.out.println("char at index 2 = " + str.charAt(2));
        System.out.println("char at last index = "+str.charAt(str.length()-1));
        System.out.println("uppercase ="+str.toUpperCase());
        System.out.println("lowercase = "+str.toLowerCase());
        System.out.println("substring(0-9): " +str.substring(0,10));
        System.out.println("Equals (Tripillar Solutions): "+ str.equals("Tripillar solutions"));
        System.out.println("Equals (Tripillar solutions):"+ str.equalsIgnoreCase("tripillar solutions"));
        String jumbled = "Sheethal1Is1From1EEE1Sec1B";
        // converting the string into an array->
        // Sheethal, Is, From, EEE, Sec, B (it shd look like this)
        String[] words = jumbled.split("1");
        System.out.println(words[3]);
        System.out.println(words[0]);
        String jumbled1 = "Sapthagiri college of engineering";
        String[] words1 = jumbled1.split(" ");
        System.out.println(words1[2]);
        String name = "    Shadow    ";
        System.out.println(name.trim()); // removes spaces from start and end.
        char[] letters = {'M', 'a', 'n', 'j', 'u'};
        // Manju
        // String word = letters.toString(); // it only works for r
        String word = new String(letters);
        System.out.println(letters);

    }
}
