package com.basics.oops.Pillars.inheritance.multiple;

public interface Icecream1 {
    String icecream1();
}
interface Icecream2 {
    String icecream2();
}
interface Icecream3 {
    String icecream3();
}
class Icecreams implements Icecream1, Icecream2, Icecream3 {
    @Override
    public String icecream1() {
        return "Butterscotch";
    }
    @Override
    public String icecream2() {
        return "Chocolate";
    }
    @Override
    public String icecream3() {
        return "Strawberry";
    }
    public static void main(String[] args) {
        Icecreams icecreams = new Icecreams();
        String s1 = icecreams.icecream1();
        System.out.println(s1);  // directly we can write -> sout(customer likes: + Icecreams.icecream1
        String s2 = icecreams.icecream2();
        System.out.println(s2); // -> sout(customer likes: + Icecreams.icecream2
        String s3 = icecreams.icecream3();
        System.out.println(s3); // -> sout(customer likes: + Icecream.icecream3
    }
}

