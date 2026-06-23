package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class HotelManagementSystem {

    public static void openDashboard() {

        JFrame frame =
                new JFrame(
                        "Hotel Management System"
                );

        ArrayList<Customer> customers =
                new ArrayList<>();

        ArrayList<Room> rooms =
                new ArrayList<>();

        ArrayList<Booking> bookings =
                new ArrayList<>();

        frame.setSize(1100, 750);

        frame.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        JTabbedPane tabbedPane =
                new JTabbedPane();

        JPanel customerPanel =
                new JPanel();

        customerPanel.setLayout(null);

        JLabel customerIdLabel =
                new JLabel("Customer ID:");

        customerIdLabel.setBounds(30, 30, 120, 25);

        JTextField customerIdField =
                new JTextField();

        customerIdField.setBounds(170, 30, 150, 25);

        JLabel customerNameLabel =
                new JLabel("Customer Name:");

        customerNameLabel.setBounds(30, 70, 120, 25);

        JTextField customerNameField =
                new JTextField();

        customerNameField.setBounds(170, 70, 150, 25);

        JLabel phoneLabel =
                new JLabel("Phone:");

        phoneLabel.setBounds(30, 110, 120, 25);

        JTextField phoneField =
                new JTextField();

        phoneField.setBounds(170, 110, 150, 25);

        JButton registerCustomerButton =
                new JButton("Register Customer");

        registerCustomerButton.setBounds(
                30,
                170,
                170,
                30
        );

        JButton deleteCustomerButton =
                new JButton("Delete Customer");

        deleteCustomerButton.setBounds(
                220,
                170,
                150,
                30
        );

        JTextField customerSearchField =
                new JTextField();

        customerSearchField.setBounds(
                450,
                170,
                150,
                30
        );

        JButton searchCustomerButton =
                new JButton("Search");

        searchCustomerButton.setBounds(
                620,
                170,
                100,
                30
        );

        String[] customerColumns = {
                "Customer ID",
                "Customer Name",
                "Phone"
        };

        DefaultTableModel customerModel =
                new DefaultTableModel(
                        customerColumns,
                        0
                );

        JTable customerTable =
                new JTable(customerModel);

        JScrollPane customerScrollPane =
                new JScrollPane(customerTable);

        customerScrollPane.setBounds(
                30,
                240,
                900,
                320
        );

        customerPanel.add(customerIdLabel);
        customerPanel.add(customerIdField);

        customerPanel.add(customerNameLabel);
        customerPanel.add(customerNameField);

        customerPanel.add(phoneLabel);
        customerPanel.add(phoneField);

        customerPanel.add(registerCustomerButton);
        customerPanel.add(deleteCustomerButton);

        customerPanel.add(customerSearchField);
        customerPanel.add(searchCustomerButton);

        customerPanel.add(customerScrollPane);

        JPanel roomPanel =
                new JPanel();

        roomPanel.setLayout(null);

        JLabel roomNumberLabel =
                new JLabel("Room Number:");

        roomNumberLabel.setBounds(
                30,
                30,
                120,
                25
        );

        JTextField roomNumberField =
                new JTextField();

        roomNumberField.setBounds(
                170,
                30,
                150,
                25
        );

        JLabel roomTypeLabel =
                new JLabel("Room Type:");

        roomTypeLabel.setBounds(
                30,
                70,
                120,
                25
        );

        JTextField roomTypeField =
                new JTextField();

        roomTypeField.setBounds(
                170,
                70,
                150,
                25
        );

        JButton addRoomButton =
                new JButton("Add Room");

        addRoomButton.setBounds(
                30,
                130,
                120,
                30
        );

        JButton availabilityButton =
                new JButton("Check Availability");

        availabilityButton.setBounds(
                170,
                130,
                170,
                30
        );

        String[] roomColumns = {
                "Room Number",
                "Room Type",
                "Available"
        };

        DefaultTableModel roomModel =
                new DefaultTableModel(
                        roomColumns,
                        0
                );

        JTable roomTable =
                new JTable(roomModel);

        JScrollPane roomScrollPane =
                new JScrollPane(roomTable);

        roomScrollPane.setBounds(
                30,
                220,
                900,
                320
        );

        roomPanel.add(roomNumberLabel);
        roomPanel.add(roomNumberField);

        roomPanel.add(roomTypeLabel);
        roomPanel.add(roomTypeField);

        roomPanel.add(addRoomButton);
        roomPanel.add(availabilityButton);

        roomPanel.add(roomScrollPane);

        JPanel bookingPanel =
                new JPanel();

        bookingPanel.setLayout(null);

        JLabel bookingIdLabel =
                new JLabel("Booking ID:");

        bookingIdLabel.setBounds(
                30,
                30,
                120,
                25
        );

        JTextField bookingIdField =
                new JTextField();

        bookingIdField.setBounds(
                170,
                30,
                150,
                25
        );

        JLabel bookingCustomerLabel =
                new JLabel("Customer ID:");

        bookingCustomerLabel.setBounds(
                30,
                70,
                120,
                25
        );

        JTextField bookingCustomerField =
                new JTextField();

        bookingCustomerField.setBounds(
                170,
                70,
                150,
                25
        );

        JLabel bookingRoomLabel =
                new JLabel("Room Number:");

        bookingRoomLabel.setBounds(
                30,
                110,
                120,
                25
        );

        JTextField bookingRoomField =
                new JTextField();

        bookingRoomField.setBounds(
                170,
                110,
                150,
                25
        );

        JLabel daysLabel =
                new JLabel("Days:");

        daysLabel.setBounds(
                30,
                150,
                120,
                25
        );

        JTextField daysField =
                new JTextField();

        daysField.setBounds(
                170,
                150,
                150,
                25
        );

        JButton checkInButton =
                new JButton("Check In");

        checkInButton.setBounds(
                30,
                210,
                120,
                30
        );

        JButton checkOutButton =
                new JButton("Check Out");

        checkOutButton.setBounds(
                170,
                210,
                120,
                30
        );

        JButton billButton =
                new JButton("Generate Bill");

        billButton.setBounds(
                310,
                210,
                150,
                30
        );

        String[] bookingColumns = {
                "Booking ID",
                "Customer ID",
                "Room Number",
                "Days",
                "Bill"
        };

        DefaultTableModel bookingModel =
                new DefaultTableModel(
                        bookingColumns,
                        0
                );

        JTable bookingTable =
                new JTable(bookingModel);

        JScrollPane bookingScrollPane =
                new JScrollPane(bookingTable);

        bookingScrollPane.setBounds(
                30,
                280,
                900,
                280
        );

        bookingPanel.add(bookingIdLabel);
        bookingPanel.add(bookingIdField);

        bookingPanel.add(bookingCustomerLabel);
        bookingPanel.add(bookingCustomerField);

        bookingPanel.add(bookingRoomLabel);
        bookingPanel.add(bookingRoomField);

        bookingPanel.add(daysLabel);
        bookingPanel.add(daysField);

        bookingPanel.add(checkInButton);
        bookingPanel.add(checkOutButton);
        bookingPanel.add(billButton);

        bookingPanel.add(bookingScrollPane);

        tabbedPane.addTab(
                "Customers",
                customerPanel
        );

        tabbedPane.addTab(
                "Rooms",
                roomPanel
        );

        tabbedPane.addTab(
                "Bookings",
                bookingPanel
        );

        frame.add(tabbedPane);

        registerCustomerButton.addActionListener(e -> {

            try {

                String id =
                        customerIdField.getText().trim();

                String name =
                        customerNameField.getText().trim();

                String phone =
                        phoneField.getText().trim();

                if (id.isEmpty()
                        || name.isEmpty()
                        || phone.isEmpty()) {

                    throw new Exception(
                            "All customer fields are required."
                    );
                }

                Customer customer =
                        new Customer(
                                id,
                                name,
                                phone
                        );

                customers.add(customer);

                customerModel.addRow(
                        new Object[]{
                                customer.getCustomerId(),
                                customer.getCustomerName(),
                                customer.getPhoneNumber()
                        }
                );

                customerIdField.setText("");
                customerNameField.setText("");
                phoneField.setText("");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage()
                );
            }
        });

        addRoomButton.addActionListener(e -> {

            try {

                String roomNumber =
                        roomNumberField.getText().trim();

                String roomType =
                        roomTypeField.getText().trim();

                if (roomNumber.isEmpty()
                        || roomType.isEmpty()) {

                    throw new Exception(
                            "All room fields are required."
                    );
                }

                Room room =
                        new Room(
                                roomNumber,
                                roomType,
                                true
                        );

                rooms.add(room);

                roomModel.addRow(
                        new Object[]{
                                room.getRoomNumber(),
                                room.getRoomType(),
                                "Available"
                        }
                );

                roomNumberField.setText("");
                roomTypeField.setText("");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage()
                );
            }
        });

        searchCustomerButton.addActionListener(e -> {

            String searchId =
                    customerSearchField.getText().trim();

            boolean found = false;

            for (int i = 0;
                 i < customerModel.getRowCount();
                 i++) {

                String customerId =
                        customerModel
                                .getValueAt(i, 0)
                                .toString();

                if (customerId.equals(searchId)) {

                    customerTable.setRowSelectionInterval(
                            i,
                            i
                    );

                    found = true;
                    break;
                }
            }

            if (!found) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Customer not found."
                );
            }
        });

        deleteCustomerButton.addActionListener(e -> {

            int selectedRow =
                    customerTable.getSelectedRow();

            if (selectedRow == -1) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Select a customer first."
                );

                return;
            }

            String customerId =
                    customerModel
                            .getValueAt(selectedRow, 0)
                            .toString();

            customers.removeIf(customer ->
                    customer.getCustomerId()
                            .equals(customerId));

            customerModel.removeRow(selectedRow);
        });

        checkInButton.addActionListener(e -> {

            try {

                String bookingId =
                        bookingIdField.getText().trim();

                String customerId =
                        bookingCustomerField.getText().trim();

                String roomNumber =
                        bookingRoomField.getText().trim();

                int days =
                        Integer.parseInt(
                                daysField.getText().trim()
                        );

                boolean customerFound = false;

                for (Customer customer : customers) {

                    if (customer.getCustomerId()
                            .equals(customerId)) {

                        customerFound = true;
                        break;
                    }
                }

                if (!customerFound) {

                    throw new Exception(
                            "Customer not found."
                    );
                }

                Room selectedRoom = null;

                for (Room room : rooms) {

                    if (room.getRoomNumber()
                            .equals(roomNumber)) {

                        selectedRoom = room;
                        break;
                    }
                }

                if (selectedRoom == null) {

                    throw new Exception(
                            "Room not found."
                    );
                }

                if (!selectedRoom.isAvailable()) {

                    throw new Exception(
                            "Room already occupied."
                    );
                }

                selectedRoom.setAvailable(false);

                Booking booking =
                        new Booking(
                                bookingId,
                                customerId,
                                roomNumber,
                                days
                        );

                bookings.add(booking);

                bookingModel.addRow(
                        new Object[]{
                                booking.getBookingId(),
                                booking.getCustomerId(),
                                booking.getRoomNumber(),
                                booking.getDays(),
                                booking.getBill()
                        }
                );

                for (int i = 0;
                     i < roomModel.getRowCount();
                     i++) {

                    if (roomModel
                            .getValueAt(i, 0)
                            .toString()
                            .equals(roomNumber)) {

                        roomModel.setValueAt(
                                "Occupied",
                                i,
                                2
                        );

                        break;
                    }
                }

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage()
                );
            }
        });

        checkOutButton.addActionListener(e -> {

            int selectedRow =
                    bookingTable.getSelectedRow();

            if (selectedRow == -1) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Select a booking."
                );

                return;
            }

            String roomNumber =
                    bookingModel
                            .getValueAt(selectedRow, 2)
                            .toString();

            bookings.remove(selectedRow);

            bookingModel.removeRow(selectedRow);

            for (Room room : rooms) {

                if (room.getRoomNumber()
                        .equals(roomNumber)) {

                    room.setAvailable(true);
                }
            }

            for (int i = 0;
                 i < roomModel.getRowCount();
                 i++) {

                if (roomModel
                        .getValueAt(i, 0)
                        .toString()
                        .equals(roomNumber)) {

                    roomModel.setValueAt(
                            "Available",
                            i,
                            2
                    );

                    break;
                }
            }
        });

        availabilityButton.addActionListener(e -> {

            String roomNumber =
                    roomNumberField.getText().trim();

            for (Room room : rooms) {

                if (room.getRoomNumber()
                        .equals(roomNumber)) {

                    JOptionPane.showMessageDialog(
                            frame,
                            room.isAvailable()
                                    ? "Available"
                                    : "Occupied"
                    );

                    return;
                }
            }

            JOptionPane.showMessageDialog(
                    frame,
                    "Room not found."
            );
        });

        billButton.addActionListener(e -> {

            int selectedRow =
                    bookingTable.getSelectedRow();

            if (selectedRow == -1) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Select a booking."
                );

                return;
            }

            String bookingId =
                    bookingModel
                            .getValueAt(selectedRow, 0)
                            .toString();

            for (Booking booking : bookings) {

                if (booking.getBookingId()
                        .equals(bookingId)) {

                    JOptionPane.showMessageDialog(
                            frame,
                            "Booking ID: "
                                    + booking.getBookingId()
                                    + "\nCustomer ID: "
                                    + booking.getCustomerId()
                                    + "\nRoom Number: "
                                    + booking.getRoomNumber()
                                    + "\nDays: "
                                    + booking.getDays()
                                    + "\nTotal Bill: ₹"
                                    + booking.getBill()
                    );

                    break;
                }
            }
        });

        frame.setVisible(true);
    }
}