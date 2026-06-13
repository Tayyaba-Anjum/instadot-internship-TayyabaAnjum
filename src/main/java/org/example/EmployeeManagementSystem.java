package org.example;

import javax.swing.* ;
import javax.swing.table.DefaultTableModel;

public class EmployeeManagementSystem {
    public static void main(String[] args){
        JFrame frame= new JFrame("Employee management system");
        frame.setSize(800,600);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel idLabel = new JLabel("Employee ID:");
        idLabel.setBounds(30, 30, 100, 25);

        JTextField idField = new JTextField();
        idField.setBounds(140, 30, 150, 25);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(30, 70, 100, 25);

        JTextField nameField = new JTextField();
        nameField.setBounds(140, 70, 150, 25);

        JLabel deptLabel = new JLabel("Department:");
        deptLabel.setBounds(30, 110, 100, 25);

        JTextField deptField = new JTextField();
        deptField.setBounds(140, 110, 150, 25);

        JLabel salaryLabel = new JLabel("Salary:");
        salaryLabel.setBounds(30, 150, 100, 25);

        JTextField salaryField = new JTextField();
        salaryField.setBounds(140, 150, 150, 25);

        frame.add(idLabel);
        frame.add(idField);

        frame.add(nameLabel);
        frame.add(nameField);

        frame.add(deptLabel);
        frame.add(deptField);

        frame.add(salaryLabel);
        frame.add(salaryField);

        JButton addButton = new JButton("Add");
        addButton.setBounds(30, 200, 80, 30);

        JButton editButton = new JButton("Edit");
        editButton.setBounds(120, 200, 80, 30);

        JButton deleteButton = new JButton("Delete");
        deleteButton.setBounds(210, 200, 80, 30);

        JButton searchButton = new JButton("Search");
        searchButton.setBounds(300, 200, 90, 30);

        frame.add(addButton);
        frame.add(editButton);
        frame.add(deleteButton);
        frame.add(searchButton);

        String[] columns = {"ID", "Name", "Department", "Salary"};

        DefaultTableModel model = new DefaultTableModel(columns, 0);

        JTable employeeTable = new JTable(model);

        employeeTable.getSelectionModel().addListSelectionListener(e -> {

            int selectedRow = employeeTable.getSelectedRow();

            if (selectedRow != -1) {

                idField.setText(model.getValueAt(selectedRow, 0).toString());
                nameField.setText(model.getValueAt(selectedRow, 1).toString());
                deptField.setText(model.getValueAt(selectedRow, 2).toString());
                salaryField.setText(model.getValueAt(selectedRow, 3).toString());

            }
        });

        JScrollPane scrollPane = new JScrollPane(employeeTable);
        scrollPane.setBounds(30, 260, 700, 250);

        frame.add(scrollPane);

        addButton.addActionListener(e -> {

            String id = idField.getText();
            String name = nameField.getText();
            String department = deptField.getText();
            String salary = salaryField.getText();

            model.addRow(new Object[]{
                    id,
                    name,
                    department,
                    salary
            });

            idField.setText("");
            nameField.setText("");
            deptField.setText("");
            salaryField.setText("");

        });

        editButton.addActionListener(e -> {

            int selectedRow = employeeTable.getSelectedRow();

            if (selectedRow != -1) {

                model.setValueAt(idField.getText(), selectedRow, 0);
                model.setValueAt(nameField.getText(), selectedRow, 1);
                model.setValueAt(deptField.getText(), selectedRow, 2);
                model.setValueAt(salaryField.getText(), selectedRow, 3);

            } else {

                JOptionPane.showMessageDialog(frame,
                        "Please select a row to edit.");

            }
        });

        deleteButton.addActionListener(e -> {

            int selectedRow = employeeTable.getSelectedRow();

            if (selectedRow != -1) {

                model.removeRow(selectedRow);

            } else {

                JOptionPane.showMessageDialog(frame,
                        "Please select a row to delete.");

            }
        });

        searchButton.addActionListener(e -> {

            String searchName = nameField.getText();

            boolean found = false;

            for (int i = 0; i < model.getRowCount(); i++) {

                String employeeName =
                        model.getValueAt(i, 1).toString();

                if (employeeName.equalsIgnoreCase(searchName)) {

                    employeeTable.setRowSelectionInterval(i, i);

                    found = true;
                    break;
                }
            }

            if (!found) {

                JOptionPane.showMessageDialog(frame,
                        "Employee not found.");

            }
        });

        frame.setVisible(true);
    }
}
