package com.example;

public class Customer {

    private int id;
    private String name;
    private Address address;

    public Customer() {}

    public Customer(int id, String name, Address address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    public void displayCustomer() {
        System.out.println("Customer ID: " + id);
        System.out.println("Customer Name: " + name);
        address.displayAddress();
    }
}