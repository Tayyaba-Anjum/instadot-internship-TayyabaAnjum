package org.example;

public class Employee {

    private String id;
    private String name;
    private String attendance;

    public Employee(String id,
                    String name,
                    String attendance) {

        this.id = id;
        this.name = name;
        this.attendance = attendance;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAttendance() {
        return attendance;
    }
}