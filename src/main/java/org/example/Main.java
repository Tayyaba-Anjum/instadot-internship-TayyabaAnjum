package org.example;

public class Main {
    public static void main(String[] args) {

        System.out.println("===== SYSTEM INFORMATION =====");

        System.out.println("OS Name: " +
                System.getProperty("os.name"));

        System.out.println("OS Version: " +
                System.getProperty("os.version"));

        System.out.println("Java Version: " +
                System.getProperty("java.version"));

        System.out.println("Java Home: " +
                System.getProperty("java.home"));

        System.out.println("Workspace Directory: " +
                System.getProperty("user.dir"));
    }
}