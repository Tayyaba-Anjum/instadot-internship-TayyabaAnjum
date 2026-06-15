package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class StudentAttendanceSystem {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Student Attendance Management System");

        frame.setSize(900, 600);

        frame.setLayout(null);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel idLabel = new JLabel("Student ID:");
        idLabel.setBounds(30, 30, 100, 25);

        JTextField idField = new JTextField();
        idField.setBounds(150, 30, 150, 25);

        JLabel nameLabel = new JLabel("Student Name:");
        nameLabel.setBounds(30, 70, 100, 25);

        JTextField nameField = new JTextField();
        nameField.setBounds(150, 70, 150, 25);

        JLabel dateLabel = new JLabel("Date:");
        dateLabel.setBounds(30, 110, 100, 25);

        JTextField dateField = new JTextField();
        dateField.setBounds(150, 110, 150, 25);

        JLabel statusLabel = new JLabel("Status:");
        statusLabel.setBounds(30, 150, 100, 25);

        JTextField statusField = new JTextField();
        statusField.setBounds(150, 150, 150, 25);

        frame.add(idLabel);
        frame.add(idField);

        frame.add(nameLabel);
        frame.add(nameField);

        frame.add(dateLabel);
        frame.add(dateField);

        frame.add(statusLabel);
        frame.add(statusField);

        JButton addButton = new JButton("Add");
        addButton.setBounds(30, 210, 80, 30);

        JButton editButton = new JButton("Edit");
        editButton.setBounds(120, 210, 80, 30);

        JButton deleteButton = new JButton("Delete");
        deleteButton.setBounds(210, 210, 80, 30);

        JButton searchButton = new JButton("Search");
        searchButton.setBounds(300, 210, 90, 30);

        JLabel searchLabel = new JLabel("Search Name:");
        searchLabel.setBounds(420, 210, 100, 30);

        JTextField searchField = new JTextField();
        searchField.setBounds(520, 210, 150, 30);

        frame.add(searchLabel);
        frame.add(searchField);

        frame.add(addButton);
        frame.add(editButton);
        frame.add(deleteButton);
        frame.add(searchButton);

        String[] columns = {
                "Student ID",
                "Student Name",
                "Date",
                "Status"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0);

        JTable attendanceTable = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(attendanceTable);

        scrollPane.setBounds(30, 270, 800, 250);

        frame.add(scrollPane);

        addButton.addActionListener(e -> {

            try {

                String id = idField.getText().trim();
                String name = nameField.getText().trim();
                String date = dateField.getText().trim();
                String status = statusField.getText().trim();

                if (id.isEmpty() ||
                        name.isEmpty() ||
                        date.isEmpty() ||
                        status.isEmpty()) {

                    throw new Exception("All fields are required.");
                }

                if (!status.equalsIgnoreCase("Present")
                        && !status.equalsIgnoreCase("Absent")) {

                    throw new Exception(
                            "Status must be Present or Absent."
                    );
                }

                model.addRow(new Object[]{
                        id,
                        name,
                        date,
                        status
                });

                idField.setText("");
                nameField.setText("");
                dateField.setText("");
                statusField.setText("");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage()
                );
            }
        });

        attendanceTable.getSelectionModel().addListSelectionListener(e -> {

            int selectedRow = attendanceTable.getSelectedRow();

            if (selectedRow != -1) {

                idField.setText(
                        model.getValueAt(selectedRow, 0).toString());

                nameField.setText(
                        model.getValueAt(selectedRow, 1).toString());

                dateField.setText(
                        model.getValueAt(selectedRow, 2).toString());

                statusField.setText(
                        model.getValueAt(selectedRow, 3).toString());
            }
        });

        editButton.addActionListener(e -> {

            int selectedRow = attendanceTable.getSelectedRow();

            if (selectedRow != -1) {

                model.setValueAt(idField.getText(),
                        selectedRow, 0);

                model.setValueAt(nameField.getText(),
                        selectedRow, 1);

                model.setValueAt(dateField.getText(),
                        selectedRow, 2);

                model.setValueAt(statusField.getText(),
                        selectedRow, 3);

            } else {

                JOptionPane.showMessageDialog(
                        frame,
                        "Please select a row to edit."
                );
            }
        });

        deleteButton.addActionListener(e -> {

            int selectedRow = attendanceTable.getSelectedRow();

            if (selectedRow != -1) {

                model.removeRow(selectedRow);

            } else {

                JOptionPane.showMessageDialog(
                        frame,
                        "Please select a row to delete."
                );
            }
        });

        searchButton.addActionListener(e -> {

            String searchName = searchField.getText().trim();

            boolean found = false;

            for (int i = 0;
                 i < model.getRowCount();
                 i++) {

                String studentName =
                        model.getValueAt(i, 1).toString();

                if (studentName.equalsIgnoreCase(searchName)) {

                    attendanceTable.setRowSelectionInterval(i, i);

                    found = true;
                    break;
                }
            }

            if (!found) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Student not found."
                );
            }
        });

        frame.setVisible(true);
    }
}