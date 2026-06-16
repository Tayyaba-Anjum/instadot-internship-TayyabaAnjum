package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class StudentManagementSystem {

    public static void openDashboard() {

        JFrame frame =
                new JFrame("Student Management System");

        frame.setSize(900, 600);
        frame.setLayout(null);

        frame.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        // Student ID
        JLabel idLabel = new JLabel("Student ID:");
        idLabel.setBounds(30, 30, 100, 25);

        JTextField idField = new JTextField();
        idField.setBounds(140, 30, 150, 25);

        // Student Name
        JLabel nameLabel = new JLabel("Student Name:");
        nameLabel.setBounds(30, 70, 100, 25);

        JTextField nameField = new JTextField();
        nameField.setBounds(140, 70, 150, 25);

        // Course
        JLabel courseLabel = new JLabel("Course:");
        courseLabel.setBounds(30, 110, 100, 25);

        JTextField courseField = new JTextField();
        courseField.setBounds(140, 110, 150, 25);

        frame.add(idLabel);
        frame.add(idField);

        frame.add(nameLabel);
        frame.add(nameField);

        frame.add(courseLabel);
        frame.add(courseField);

        // Buttons
        JButton addButton = new JButton("Add");
        addButton.setBounds(30, 170, 80, 30);

        JButton editButton = new JButton("Edit");
        editButton.setBounds(120, 170, 80, 30);

        JButton deleteButton = new JButton("Delete");
        deleteButton.setBounds(210, 170, 80, 30);

        frame.add(addButton);
        frame.add(editButton);
        frame.add(deleteButton);

// Search Components
        JLabel searchLabel = new JLabel("Search Name:");
        searchLabel.setBounds(350, 170, 100, 30);

        JTextField searchField = new JTextField();
        searchField.setBounds(450, 170, 150, 30);

        JButton searchButton = new JButton("Search");
        searchButton.setBounds(610, 170, 90, 30);

        frame.add(searchLabel);
        frame.add(searchField);
        frame.add(searchButton);

// Sort Button
        JButton sortButton = new JButton("Sort by ID");
        sortButton.setBounds(710, 170, 120, 30);

        frame.add(sortButton);

// Table
        String[] columns = {
                "Student ID",
                "Student Name",
                "Course"
        };

        DefaultTableModel model =
                new DefaultTableModel(columns, 0);

        JTable studentTable =
                new JTable(model);

        JScrollPane scrollPane =
                new JScrollPane(studentTable);

        scrollPane.setBounds(30, 230, 800, 250);

        frame.add(scrollPane);

        addButton.addActionListener(e -> {

            try {

                String id = idField.getText().trim();
                String name = nameField.getText().trim();
                String course = courseField.getText().trim();

                if (id.isEmpty() ||
                        name.isEmpty() ||
                        course.isEmpty()) {

                    throw new Exception(
                            "All fields are required."
                    );
                }

                try {
                    Integer.parseInt(id);
                } catch (NumberFormatException ex) {
                    throw new Exception(
                            "Student ID must be a number."
                    );
                }

                model.addRow(new Object[]{
                        id,
                        name,
                        course
                });

                idField.setText("");
                nameField.setText("");
                courseField.setText("");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage()
                );
            }
        });

        studentTable.getSelectionModel().addListSelectionListener(e -> {

            int selectedRow = studentTable.getSelectedRow();

            if (selectedRow != -1) {

                idField.setText(
                        model.getValueAt(selectedRow, 0).toString());

                nameField.setText(
                        model.getValueAt(selectedRow, 1).toString());

                courseField.setText(
                        model.getValueAt(selectedRow, 2).toString());
            }
        });

        editButton.addActionListener(e -> {

            int selectedRow = studentTable.getSelectedRow();

            if (selectedRow != -1) {

                model.setValueAt(
                        idField.getText(),
                        selectedRow,
                        0
                );

                model.setValueAt(
                        nameField.getText(),
                        selectedRow,
                        1
                );

                model.setValueAt(
                        courseField.getText(),
                        selectedRow,
                        2
                );

            } else {

                JOptionPane.showMessageDialog(
                        frame,
                        "Please select a row to edit."
                );
            }
        });

        deleteButton.addActionListener(e -> {

            int selectedRow = studentTable.getSelectedRow();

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

            String searchName =
                    searchField.getText().trim();

            if (searchName.isEmpty()) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Enter a name to search."
                );

                return;
            }

            boolean found = false;

            for (int i = 0;
                 i < model.getRowCount();
                 i++) {

                String studentName =
                        model.getValueAt(i, 1).toString();

                if (studentName.equalsIgnoreCase(
                        searchName)) {

                    studentTable.setRowSelectionInterval(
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
                        "Student not found."
                );
            }
        });

        sortButton.addActionListener(e -> {

            int rowCount = model.getRowCount();

            for (int i = 0; i < rowCount - 1; i++) {

                for (int j = 0; j < rowCount - i - 1; j++) {

                    int id1 = Integer.parseInt(
                            model.getValueAt(j, 0).toString());

                    int id2 = Integer.parseInt(
                            model.getValueAt(j + 1, 0).toString());

                    if (id1 > id2) {

                        Object tempId =
                                model.getValueAt(j, 0);

                        Object tempName =
                                model.getValueAt(j, 1);

                        Object tempCourse =
                                model.getValueAt(j, 2);

                        model.setValueAt(
                                model.getValueAt(j + 1, 0),
                                j,
                                0
                        );

                        model.setValueAt(
                                model.getValueAt(j + 1, 1),
                                j,
                                1
                        );

                        model.setValueAt(
                                model.getValueAt(j + 1, 2),
                                j,
                                2
                        );

                        model.setValueAt(
                                tempId,
                                j + 1,
                                0
                        );

                        model.setValueAt(
                                tempName,
                                j + 1,
                                1
                        );

                        model.setValueAt(
                                tempCourse,
                                j + 1,
                                2
                        );
                    }
                }
            }
        });

        frame.setVisible(true);
    }
}