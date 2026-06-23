package org.example;

public class Customer {

    private String customerId;
    private String customerName;
    private String phoneNumber;

    public Customer(String customerId,
                    String customerName,
                    String phoneNumber) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}