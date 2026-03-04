package com.basics.oops.Pillars.inheritance.hierarchical;

public class User {
    void role() {
        System.out.println("generic user");
    }
}
class Admin extends User {
    @Override
    void role() {
        System.out.println("admin user");
    }
}
class Guest extends User {
    @Override
    void role() {
        System.out.println("guest user");
    }
}
class Demo {
    public static void main(String[] args) {
        User user = new User();
        user.role();
        //upcasting
        User user1 = new Admin();
        user1.role();
        User user2 = new Guest();
        user2.role();
    }
}
// the reference doesn't matter - the object matters