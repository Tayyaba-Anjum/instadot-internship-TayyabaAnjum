package org.example;

public class Booking {

    private String bookingId;
    private String customerId;
    private String roomNumber;
    private int days;
    private double bill;

    public Booking(String bookingId,
                   String customerId,
                   String roomNumber,
                   int days) {

        this.bookingId = bookingId;
        this.customerId = customerId;
        this.roomNumber = roomNumber;
        this.days = days;
        this.bill = calculateBill();
    }

    public double calculateBill() {
        return days * 2000;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public int getDays() {
        return days;
    }

    public double getBill() {
        return bill;
    }
}