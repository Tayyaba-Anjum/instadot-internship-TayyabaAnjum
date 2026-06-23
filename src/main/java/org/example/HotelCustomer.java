package org.example;

public class HotelCustomer extends Customer {

    private String roomNumber;

    public HotelCustomer(String customerId,
                         String customerName,
                         String phoneNumber,
                         String roomNumber) {

        super(customerId,
                customerName,
                phoneNumber);

        this.roomNumber = roomNumber;
    }

    public String getRoomNumber() {
        return roomNumber;
    }
}