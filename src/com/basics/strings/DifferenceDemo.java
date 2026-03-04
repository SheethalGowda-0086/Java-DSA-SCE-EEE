package com.basics.strings;

public class DifferenceDemo {
    public static void main(String[] args) {
        String s = "java";
        // hashcode -> unique id or no. gvn by JVM.
        System.out.println("String before: "+ s.hashCode());
        s = s+"DSA";
        System.out.println("String after: "+s.hashCode());
        // this proves that strings are IMMUTABLE.
    // for (int i=0; i<1000; i++) {
    //      s=s+"DSA";
    //   } this is bad bcoz it will create 1000 objects.
    // to do this we hv 2 spcl MUTABLE strings
    // StringsBuffer and StringBuilder -> java.lang
    StringBuilder builder = new StringBuilder("java");
        System.out.println("Builder bfr: "+builder.hashCode());
        builder.append("DSA");
        System.out.println("Builder aftr: "+builder.hashCode());

    }
}
