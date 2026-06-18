package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class EmployeeAttendanceManagementSystem {

    public static void updateAttendanceCount(
            DefaultTableModel model,
            JLabel presentLabel,
            JLabel absentLabel) {

        int presentCount = 0;
        int absentCount = 0;

        for (int i = 0; i < model.getRowCount(); i++) {

            String attendance =
                    model.getValueAt(i, 2).toString();

            if (attendance.equals("Present")) {

                presentCount++;

            } else if (attendance.equals("Absent")) {

                absentCount++;
            }
        }

        presentLabel.setText(
                "Total Present: " + presentCount
        );

        absentLabel.setText(
                "Total Absent: " + absentCount
        );
    }

    public static void openDashboard(){
        JFrame frame=new JFrame("Employee Management System");
        frame.setSize(900,500);
        frame.setLayout(null);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel idLabel = new JLabel("Employee ID:");
        idLabel.setBounds(30, 30, 100, 25);

        JTextField idField = new JTextField();
        idField.setBounds(150, 30, 150, 25);

        JLabel nameLabel=new JLabel("Employee Name:");
        nameLabel.setBounds(30,70,120,25);

        JTextField nameField=new JTextField();
        nameField.setBounds(150,70,150,25);

        JLabel attendanceLabel=new JLabel("Attendance:");
        attendanceLabel.setBounds(30,110,100,25);

        String[] attendanceOptions={"Present","Absent"};

        JComboBox<String> attendanceBox=new JComboBox<>(attendanceOptions);
        attendanceBox.setBounds(150,110,150,25);

        JButton addButton=new JButton("Add");
        addButton.setBounds(30,170,80,30);

        JButton updateButton=new JButton("Update");
        updateButton.setBounds(120,170,90,30);

        JButton deleteButton=new JButton("Delete");
        deleteButton.setBounds(220,170,90,30);

        JLabel searchLabel=new JLabel("Search:");
        searchLabel.setBounds(350,170,60,30);

        JTextField searchField=new JTextField();
        searchField.setBounds(420,170,150,30);

        JButton searchButton=new JButton("Search");
        searchButton.setBounds(580,170,90,30);

        String[] columns={
                "Employee ID",
                "Employee Name",
                "Attendance"
        };

        DefaultTableModel model=new DefaultTableModel(columns,0);

        JTable attendanceTable=new JTable(model);
        JScrollPane scrollPane=new JScrollPane(attendanceTable);
        scrollPane.setBounds(30,230,800,250);

        JLabel presentLabel=new JLabel("Total Present: 0");
        presentLabel.setBounds(30,500,150,30);

        JLabel absentLabel=new JLabel("Total Absent: 0");
        absentLabel.setBounds(200,500,150,30);

        frame.add(idLabel);
        frame.add(idField);

        frame.add(nameLabel);
        frame.add(nameField);

        frame.add(attendanceLabel);
        frame.add(attendanceBox);

        frame.add(addButton);
        frame.add(updateButton);
        frame.add(deleteButton);

        frame.add(searchLabel);
        frame.add(searchField);
        frame.add(searchButton);

        frame.add(scrollPane);

        frame.add(presentLabel);
        frame.add(absentLabel);

        addButton.addActionListener(e->{
            try{
                String id=idField.getText().trim();
                String name=nameField.getText().trim();
                String attendance=attendanceBox.getSelectedItem().toString();
                if(id.isEmpty() || name.isEmpty()){
                    throw new Exception("All fields are required.");
                }
                try{
                    Integer.parseInt(id);
                }catch(NumberFormatException ex){
                    throw new Exception("Employee ID must be numeric.");
                }
                Employee employee=new Employee(id,name,attendance);
                model.addRow(new Object[]{
                        employee.getId(),
                        employee.getName(),
                        employee.getAttendance()
                });
                updateAttendanceCount(
                        model,
                        presentLabel,
                        absentLabel
                );
                idField.setText("");
                nameField.setText("");
            }catch (Exception ex){
                JOptionPane.showMessageDialog(frame,
                        ex.getMessage());
            }
        });

        attendanceTable.getSelectionModel().addListSelectionListener(e -> {

            int selectedRow = attendanceTable.getSelectedRow();

            if (selectedRow != -1) {

                idField.setText(
                        model.getValueAt(selectedRow, 0).toString()
                );

                nameField.setText(
                        model.getValueAt(selectedRow, 1).toString()
                );

                attendanceBox.setSelectedItem(
                        model.getValueAt(selectedRow, 2).toString()
                );
            }
        });

        updateButton.addActionListener(e -> {

            int selectedRow = attendanceTable.getSelectedRow();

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
                        attendanceBox.getSelectedItem(),
                        selectedRow,
                        2
                );

                updateAttendanceCount(
                        model,
                        presentLabel,
                        absentLabel
                );

            } else {

                JOptionPane.showMessageDialog(
                        frame,
                        "Please select an employee to update."
                );
            }
        });

        deleteButton.addActionListener(e -> {

            int selectedRow = attendanceTable.getSelectedRow();

            if (selectedRow != -1) {

                model.removeRow(selectedRow);

                updateAttendanceCount(
                        model,
                        presentLabel,
                        absentLabel
                );

            } else {

                JOptionPane.showMessageDialog(
                        frame,
                        "Please select an employee to delete."
                );
            }
        });

        searchButton.addActionListener(e -> {

            String searchName =
                    searchField.getText().trim();

            boolean found = false;

            for (int i = 0;
                 i < model.getRowCount();
                 i++) {

                String employeeName =
                        model.getValueAt(i, 1).toString();

                if (employeeName.equalsIgnoreCase(
                        searchName)) {

                    attendanceTable.setRowSelectionInterval(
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
                        "Employee not found."
                );
            }
        });

        frame.setVisible(true);
    }
}

