package com.basics.oops.Pillars.encapsulation;

public class Employee {
    private int id;
    private String email;
    // setters

    public void setId(int id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    // getters -> they'll hv a return type based on the variable.

    public int getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }
}
