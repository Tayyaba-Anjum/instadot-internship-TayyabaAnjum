package org.example;

public class Room {

    private String roomNumber;
    private String roomType;
    private boolean available;

    public Room(String roomNumber,
                String roomType,
                boolean available) {

        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.available = available;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}