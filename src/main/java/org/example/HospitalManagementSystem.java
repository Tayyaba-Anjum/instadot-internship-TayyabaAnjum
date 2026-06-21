package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class HospitalManagementSystem {

    public static void openDashboard() {

        JFrame frame =
                new JFrame("Hospital Management System");

        frame.setSize(1000, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane tabbedPane =
                new JTabbedPane();

        // =========================
        // PATIENT PANEL
        // =========================

        JPanel patientPanel = new JPanel();
        patientPanel.setLayout(null);

        JLabel patientIdLabel =
                new JLabel("Patient ID:");
        patientIdLabel.setBounds(30, 30, 100, 25);

        JTextField patientIdField =
                new JTextField();
        patientIdField.setBounds(150, 30, 150, 25);

        JLabel patientNameLabel =
                new JLabel("Patient Name:");
        patientNameLabel.setBounds(30, 70, 100, 25);

        JTextField patientNameField =
                new JTextField();
        patientNameField.setBounds(150, 70, 150, 25);

        JLabel ageLabel =
                new JLabel("Age:");
        ageLabel.setBounds(30, 110, 100, 25);

        JTextField ageField =
                new JTextField();
        ageField.setBounds(150, 110, 150, 25);

        patientPanel.add(patientIdLabel);
        patientPanel.add(patientIdField);

        patientPanel.add(patientNameLabel);
        patientPanel.add(patientNameField);

        patientPanel.add(ageLabel);
        patientPanel.add(ageField);

        // Buttons

        JButton patientAddButton = new JButton("Add");
        patientAddButton.setBounds(30, 170, 80, 30);

        JButton patientUpdateButton = new JButton("Update");
        patientUpdateButton.setBounds(120, 170, 90, 30);

        JButton patientDeleteButton = new JButton("Delete");
        patientDeleteButton.setBounds(220, 170, 90, 30);

// Search

        JLabel patientSearchLabel =
                new JLabel("Search:");

        patientSearchLabel.setBounds(
                350,
                170,
                60,
                30
        );

        JTextField patientSearchField =
                new JTextField();

        patientSearchField.setBounds(
                420,
                170,
                150,
                30
        );

        JButton patientSearchButton =
                new JButton("Search");

        patientSearchButton.setBounds(
                580,
                170,
                90,
                30
        );

// Table

        String[] patientColumns = {
                "Patient ID",
                "Patient Name",
                "Age"
        };

        DefaultTableModel patientModel =
                new DefaultTableModel(
                        patientColumns,
                        0
                );

        JTable patientTable =
                new JTable(patientModel);

        JScrollPane patientScrollPane =
                new JScrollPane(patientTable);

        patientScrollPane.setBounds(
                30,
                230,
                850,
                300
        );

        patientPanel.add(patientAddButton);
        patientPanel.add(patientUpdateButton);
        patientPanel.add(patientDeleteButton);

        patientPanel.add(patientSearchLabel);
        patientPanel.add(patientSearchField);
        patientPanel.add(patientSearchButton);

        patientPanel.add(patientScrollPane);

        patientAddButton.addActionListener(e -> {

            try {

                String id =
                        patientIdField.getText().trim();

                String name =
                        patientNameField.getText().trim();

                String age =
                        ageField.getText().trim();

                if (id.isEmpty()
                        || name.isEmpty()
                        || age.isEmpty()) {

                    throw new Exception(
                            "All patient fields are required."
                    );
                }

                try {

                    Integer.parseInt(id);
                    Integer.parseInt(age);

                } catch (NumberFormatException ex) {

                    throw new Exception(
                            "Patient ID and Age must be numeric."
                    );
                }

                Patient patient =
                        new Patient(
                                id,
                                name,
                                age
                        );

                patientModel.addRow(
                        new Object[] {
                                patient.getId(),
                                patient.getName(),
                                patient.getAge()
                        }
                );

                patientIdField.setText("");
                patientNameField.setText("");
                ageField.setText("");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage()
                );
            }
        });

        patientTable.getSelectionModel().addListSelectionListener(e -> {

            int selectedRow = patientTable.getSelectedRow();

            if (selectedRow != -1) {

                patientIdField.setText(
                        patientModel.getValueAt(selectedRow, 0).toString()
                );

                patientNameField.setText(
                        patientModel.getValueAt(selectedRow, 1).toString()
                );

                ageField.setText(
                        patientModel.getValueAt(selectedRow, 2).toString()
                );
            }
        });

        patientUpdateButton.addActionListener(e -> {

            int selectedRow = patientTable.getSelectedRow();

            if (selectedRow != -1) {

                patientModel.setValueAt(
                        patientIdField.getText(),
                        selectedRow,
                        0
                );

                patientModel.setValueAt(
                        patientNameField.getText(),
                        selectedRow,
                        1
                );

                patientModel.setValueAt(
                        ageField.getText(),
                        selectedRow,
                        2
                );

            } else {

                JOptionPane.showMessageDialog(
                        frame,
                        "Select a patient first."
                );
            }
        });

        patientDeleteButton.addActionListener(e -> {

            int selectedRow = patientTable.getSelectedRow();

            if (selectedRow != -1) {

                patientModel.removeRow(selectedRow);

            } else {

                JOptionPane.showMessageDialog(
                        frame,
                        "Select a patient first."
                );
            }
        });

        patientSearchButton.addActionListener(e -> {

            String searchName =
                    patientSearchField.getText().trim();

            boolean found = false;

            for (int i = 0;
                 i < patientModel.getRowCount();
                 i++) {

                String patientName =
                        patientModel.getValueAt(i, 1).toString();

                if (patientName.equalsIgnoreCase(searchName)) {

                    patientTable.setRowSelectionInterval(i, i);

                    found = true;
                    break;
                }
            }

            if (!found) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Patient not found."
                );
            }
        });

        // =========================
        // DOCTOR PANEL
        // =========================

        JPanel doctorPanel = new JPanel();
        doctorPanel.setLayout(null);

        JLabel doctorIdLabel =
                new JLabel("Doctor ID:");
        doctorIdLabel.setBounds(30, 30, 100, 25);

        JTextField doctorIdField =
                new JTextField();
        doctorIdField.setBounds(150, 30, 150, 25);

        JLabel doctorNameLabel =
                new JLabel("Doctor Name:");
        doctorNameLabel.setBounds(30, 70, 100, 25);

        JTextField doctorNameField =
                new JTextField();
        doctorNameField.setBounds(150, 70, 150, 25);

        JLabel specializationLabel =
                new JLabel("Specialization:");
        specializationLabel.setBounds(30, 110, 100, 25);

        JTextField specializationField =
                new JTextField();
        specializationField.setBounds(150, 110, 150, 25);

        doctorPanel.add(doctorIdLabel);
        doctorPanel.add(doctorIdField);

        doctorPanel.add(doctorNameLabel);
        doctorPanel.add(doctorNameField);

        doctorPanel.add(specializationLabel);
        doctorPanel.add(specializationField);

        // Buttons

        JButton doctorAddButton =
                new JButton("Add");

        doctorAddButton.setBounds(
                30,
                170,
                80,
                30
        );

        JButton doctorUpdateButton =
                new JButton("Update");

        doctorUpdateButton.setBounds(
                120,
                170,
                90,
                30
        );

        JButton doctorDeleteButton =
                new JButton("Delete");

        doctorDeleteButton.setBounds(
                220,
                170,
                90,
                30
        );

// Search

        JLabel doctorSearchLabel =
                new JLabel("Search:");

        doctorSearchLabel.setBounds(
                350,
                170,
                60,
                30
        );

        JTextField doctorSearchField =
                new JTextField();

        doctorSearchField.setBounds(
                420,
                170,
                150,
                30
        );

        JButton doctorSearchButton =
                new JButton("Search");

        doctorSearchButton.setBounds(
                580,
                170,
                90,
                30
        );

// Table

        String[] doctorColumns = {
                "Doctor ID",
                "Doctor Name",
                "Specialization"
        };

        DefaultTableModel doctorModel =
                new DefaultTableModel(
                        doctorColumns,
                        0
                );

        JTable doctorTable =
                new JTable(doctorModel);

        JScrollPane doctorScrollPane =
                new JScrollPane(doctorTable);

        doctorScrollPane.setBounds(
                30,
                230,
                850,
                300
        );

        doctorPanel.add(doctorAddButton);
        doctorPanel.add(doctorUpdateButton);
        doctorPanel.add(doctorDeleteButton);

        doctorPanel.add(doctorSearchLabel);
        doctorPanel.add(doctorSearchField);
        doctorPanel.add(doctorSearchButton);

        doctorPanel.add(doctorScrollPane);

        doctorAddButton.addActionListener(e -> {

            try {

                String id =
                        doctorIdField.getText().trim();

                String name =
                        doctorNameField.getText().trim();

                String specialization =
                        specializationField
                                .getText()
                                .trim();

                if (id.isEmpty()
                        || name.isEmpty()
                        || specialization.isEmpty()) {

                    throw new Exception(
                            "All doctor fields are required."
                    );
                }

                try {

                    Integer.parseInt(id);

                } catch (NumberFormatException ex) {

                    throw new Exception(
                            "Doctor ID must be numeric."
                    );
                }

                Doctor doctor =
                        new Doctor(
                                id,
                                name,
                                specialization
                        );

                doctorModel.addRow(
                        new Object[] {
                                doctor.getId(),
                                doctor.getName(),
                                doctor.getSpecialization()
                        }
                );

                doctorIdField.setText("");
                doctorNameField.setText("");
                specializationField.setText("");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage()
                );
            }
        });

        doctorTable.getSelectionModel().addListSelectionListener(e -> {

            int selectedRow = doctorTable.getSelectedRow();

            if (selectedRow != -1) {

                doctorIdField.setText(
                        doctorModel.getValueAt(selectedRow, 0).toString()
                );

                doctorNameField.setText(
                        doctorModel.getValueAt(selectedRow, 1).toString()
                );

                specializationField.setText(
                        doctorModel.getValueAt(selectedRow, 2).toString()
                );
            }
        });

        doctorUpdateButton.addActionListener(e -> {

            int selectedRow = doctorTable.getSelectedRow();

            if (selectedRow != -1) {

                doctorModel.setValueAt(
                        doctorIdField.getText(),
                        selectedRow,
                        0
                );

                doctorModel.setValueAt(
                        doctorNameField.getText(),
                        selectedRow,
                        1
                );

                doctorModel.setValueAt(
                        specializationField.getText(),
                        selectedRow,
                        2
                );

            } else {

                JOptionPane.showMessageDialog(
                        frame,
                        "Select a doctor first."
                );
            }
        });

        doctorDeleteButton.addActionListener(e -> {

            int selectedRow = doctorTable.getSelectedRow();

            if (selectedRow != -1) {

                doctorModel.removeRow(selectedRow);

            } else {

                JOptionPane.showMessageDialog(
                        frame,
                        "Select a doctor first."
                );
            }
        });

        doctorSearchButton.addActionListener(e -> {

            String searchName =
                    doctorSearchField.getText().trim();

            boolean found = false;

            for (int i = 0;
                 i < doctorModel.getRowCount();
                 i++) {

                String doctorName =
                        doctorModel.getValueAt(i, 1).toString();

                if (doctorName.equalsIgnoreCase(searchName)) {

                    doctorTable.setRowSelectionInterval(i, i);

                    found = true;
                    break;
                }
            }

            if (!found) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Doctor not found."
                );
            }
        });

        // =========================
        // TABS
        // =========================

        tabbedPane.addTab(
                "Patients",
                patientPanel
        );

        tabbedPane.addTab(
                "Doctors",
                doctorPanel
        );

        frame.add(tabbedPane);

        frame.setVisible(true);
    }
}