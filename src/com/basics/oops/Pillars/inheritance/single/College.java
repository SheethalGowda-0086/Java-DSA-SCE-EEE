package com.basics.oops.Pillars.inheritance.single;

public class College {
    static String name = "SNPSU";
    String address;
    int pincode;
    College(String address, int pincode) {
        this.address = address;
        this.pincode = pincode;
    }
}
class Dept extends College {
    String block;
    int lecturercount;
    Dept(String address, int pincode, String block, int lecturercount) {
        super(address, pincode);
        this.block = block;
        this.lecturercount = lecturercount;
    }
    void details() {
        System.out.println(block + " " + lecturercount + " " + address + " " + pincode + " " + College.name);
    }

    public static void main(String[] args) {
        Dept dept = new Dept("Bengaluru", 560057, "A", 24);
        dept.details();
    }
}
/*
points to remember:
>> super.smtg - variable from parent class
>> super() - constructor of the parent class
>> don't use super. for constructor
ℹ- these are imp for interviews and vivas
 */
