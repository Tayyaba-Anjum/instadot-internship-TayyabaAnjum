package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;

import java.io.FileOutputStream;

public class HospitalManagementSystem {

    public static void openDashboard() {

        JFrame frame =
                new JFrame(
                        "Hospital Management System"
                );

        ArrayList<Patient> patients =
                new ArrayList<>();

        ArrayList<Doctor> doctors =
                new ArrayList<>();

        ArrayList<Appointment> appointments =
                new ArrayList<>();

        ArrayList<Invoice> invoices =
                new ArrayList<>();

        frame.setSize(1300, 800);

        frame.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        JTabbedPane tabbedPane =
                new JTabbedPane();

        JPanel patientPanel =
                new JPanel();

        patientPanel.setLayout(null);

        JLabel patientIdLabel = new JLabel("Patient ID:");
        patientIdLabel.setBounds(30, 30, 120, 25);

        JTextField patientIdField = new JTextField();
        patientIdField.setBounds(160, 30, 150, 25);

        JLabel patientNameLabel = new JLabel("Patient Name:");
        patientNameLabel.setBounds(30, 70, 120, 25);

        JTextField patientNameField = new JTextField();
        patientNameField.setBounds(160, 70, 150, 25);

        JLabel ageLabel = new JLabel("Age:");
        ageLabel.setBounds(30, 110, 120, 25);

        JTextField ageField = new JTextField();
        ageField.setBounds(160, 110, 150, 25);

        JLabel diseaseLabel = new JLabel("Disease:");
        diseaseLabel.setBounds(30, 150, 120, 25);

        JTextField diseaseField = new JTextField();
        diseaseField.setBounds(160, 150, 150, 25);

        JButton addPatientButton =
                new JButton("Register Patient");

        addPatientButton.setBounds(
                30,
                210,
                160,
                30
        );

        JButton updatePatientButton =
                new JButton("Update");

        updatePatientButton.setBounds(
                210,
                210,
                120,
                30
        );

        JButton deletePatientButton =
                new JButton("Delete");

        deletePatientButton.setBounds(
                350,
                210,
                120,
                30
        );

        JTextField patientSearchField =
                new JTextField();

        patientSearchField.setBounds(
                520,
                210,
                150,
                30
        );

        JButton searchPatientButton =
                new JButton("Search");

        searchPatientButton.setBounds(
                690,
                210,
                100,
                30
        );

        DefaultTableModel patientModel =
                new DefaultTableModel(
                        new String[]{
                                "Patient ID",
                                "Name",
                                "Age",
                                "Disease"
                        },
                        0
                );

        JTable patientTable =
                new JTable(patientModel);

        JScrollPane patientScroll =
                new JScrollPane(patientTable);

        patientScroll.setBounds(
                30,
                280,
                1100,
                350
        );

        patientPanel.add(patientIdLabel);
        patientPanel.add(patientIdField);
        patientPanel.add(patientNameLabel);
        patientPanel.add(patientNameField);
        patientPanel.add(ageLabel);
        patientPanel.add(ageField);
        patientPanel.add(diseaseLabel);
        patientPanel.add(diseaseField);

        patientPanel.add(addPatientButton);
        patientPanel.add(updatePatientButton);
        patientPanel.add(deletePatientButton);

        patientPanel.add(patientSearchField);
        patientPanel.add(searchPatientButton);

        patientPanel.add(patientScroll);

        JPanel doctorPanel =
                new JPanel();

        doctorPanel.setLayout(null);

        JLabel doctorIdLabel =
                new JLabel("Doctor ID:");

        doctorIdLabel.setBounds(
                30,
                30,
                120,
                25
        );

        JTextField doctorIdField =
                new JTextField();

        doctorIdField.setBounds(
                160,
                30,
                150,
                25
        );

        JLabel doctorNameLabel =
                new JLabel("Doctor Name:");

        doctorNameLabel.setBounds(
                30,
                70,
                120,
                25
        );

        JTextField doctorNameField =
                new JTextField();

        doctorNameField.setBounds(
                160,
                70,
                150,
                25
        );

        JLabel specializationLabel =
                new JLabel("Specialization:");

        specializationLabel.setBounds(
                30,
                110,
                120,
                25
        );

        JTextField specializationField =
                new JTextField();

        specializationField.setBounds(
                160,
                110,
                150,
                25
        );

        JLabel scheduleLabel =
                new JLabel("Schedule:");

        scheduleLabel.setBounds(
                30,
                150,
                120,
                25
        );

        JTextField scheduleField =
                new JTextField();

        scheduleField.setBounds(
                160,
                150,
                150,
                25
        );

        JButton addDoctorButton =
                new JButton("Add Doctor");

        addDoctorButton.setBounds(
                30,
                210,
                140,
                30
        );

        JButton updateScheduleButton =
                new JButton("Update Schedule");

        updateScheduleButton.setBounds(
                190,
                210,
                170,
                30
        );

        JTextField doctorSearchField =
                new JTextField();

        doctorSearchField.setBounds(
                520,
                210,
                150,
                30
        );

        JButton searchDoctorButton =
                new JButton("Search");

        searchDoctorButton.setBounds(
                690,
                210,
                100,
                30
        );

        DefaultTableModel doctorModel =
                new DefaultTableModel(
                        new String[]{
                                "Doctor ID",
                                "Doctor Name",
                                "Specialization",
                                "Schedule"
                        },
                        0
                );

        JTable doctorTable =
                new JTable(doctorModel);

        JScrollPane doctorScroll =
                new JScrollPane(doctorTable);

        doctorScroll.setBounds(
                30,
                280,
                1100,
                350
        );

        doctorPanel.add(doctorIdLabel);
        doctorPanel.add(doctorIdField);
        doctorPanel.add(doctorNameLabel);
        doctorPanel.add(doctorNameField);
        doctorPanel.add(specializationLabel);
        doctorPanel.add(specializationField);
        doctorPanel.add(scheduleLabel);
        doctorPanel.add(scheduleField);

        doctorPanel.add(addDoctorButton);
        doctorPanel.add(updateScheduleButton);

        doctorPanel.add(doctorSearchField);
        doctorPanel.add(searchDoctorButton);

        doctorPanel.add(doctorScroll);

        JPanel appointmentPanel =
                new JPanel();

        appointmentPanel.setLayout(null);

        JLabel appointmentIdLabel =
                new JLabel("Appointment ID:");

        appointmentIdLabel.setBounds(
                30,
                30,
                120,
                25
        );

        JTextField appointmentIdField =
                new JTextField();

        appointmentIdField.setBounds(
                180,
                30,
                150,
                25
        );

        JLabel appointmentPatientLabel =
                new JLabel("Patient ID:");

        appointmentPatientLabel.setBounds(
                30,
                70,
                120,
                25
        );

        JTextField appointmentPatientField =
                new JTextField();

        appointmentPatientField.setBounds(
                180,
                70,
                150,
                25
        );

        JLabel appointmentDoctorLabel =
                new JLabel("Doctor ID:");

        appointmentDoctorLabel.setBounds(
                30,
                110,
                120,
                25
        );

        JTextField appointmentDoctorField =
                new JTextField();

        appointmentDoctorField.setBounds(
                180,
                110,
                150,
                25
        );

        JLabel dateLabel =
                new JLabel("Date:");

        dateLabel.setBounds(
                30,
                150,
                120,
                25
        );

        JTextField dateField =
                new JTextField();

        dateField.setBounds(
                180,
                150,
                150,
                25
        );

        JButton bookButton =
                new JButton("Book Appointment");

        bookButton.setBounds(
                30,
                210,
                180,
                30
        );

        JButton cancelButton =
                new JButton("Cancel Appointment");

        cancelButton.setBounds(
                230,
                210,
                180,
                30
        );

        DefaultTableModel appointmentModel =
                new DefaultTableModel(
                        new String[]{
                                "Appointment ID",
                                "Patient ID",
                                "Doctor ID",
                                "Date"
                        },
                        0
                );

        JTable appointmentTable =
                new JTable(
                        appointmentModel
                );

        JScrollPane appointmentScroll =
                new JScrollPane(
                        appointmentTable
                );

        appointmentScroll.setBounds(
                30,
                280,
                1100,
                350
        );

        appointmentPanel.add(appointmentIdLabel);
        appointmentPanel.add(appointmentIdField);

        appointmentPanel.add(appointmentPatientLabel);
        appointmentPanel.add(appointmentPatientField);

        appointmentPanel.add(appointmentDoctorLabel);
        appointmentPanel.add(appointmentDoctorField);

        appointmentPanel.add(dateLabel);
        appointmentPanel.add(dateField);

        appointmentPanel.add(bookButton);
        appointmentPanel.add(cancelButton);

        appointmentPanel.add(appointmentScroll);

        JPanel billingPanel =
                new JPanel();

        billingPanel.setLayout(null);

        JLabel invoiceIdLabel =
                new JLabel("Invoice ID:");

        invoiceIdLabel.setBounds(
                30,
                30,
                120,
                25
        );

        JTextField invoiceIdField =
                new JTextField();

        invoiceIdField.setEditable(false);

        InvoiceDAO invoiceDAO =
                new InvoiceDAO();

        invoiceIdField.setText(
                invoiceDAO.getNextInvoiceId()
        );

        invoiceIdField.setBounds(
                180,
                30,
                150,
                25
        );

        JLabel invoicePatientLabel =
                new JLabel("Patient ID:");

        invoicePatientLabel.setBounds(
                30,
                70,
                120,
                25
        );

        JTextField invoicePatientField =
                new JTextField();

        invoicePatientField.setBounds(
                180,
                70,
                150,
                25
        );

        JLabel feeLabel =
                new JLabel("Consultation Fee:");

        feeLabel.setBounds(
                30,
                110,
                120,
                25
        );

        JTextField feeField =
                new JTextField();

        feeField.setBounds(
                180,
                110,
                150,
                25
        );

        JButton generateInvoiceButton =
                new JButton("Generate Invoice");

        generateInvoiceButton.setBounds(
                30,
                180,
                180,
                30
        );

        JButton paymentSummaryButton =
                new JButton("Payment Summary");

        paymentSummaryButton.setBounds(
                230,
                180,
                180,
                30
        );

        JButton pdfButton =
                new JButton(
                        "Generate PDF"
                );

        pdfButton.setBounds(
                430,
                180,
                180,
                30
        );

        DefaultTableModel invoiceModel =
                new DefaultTableModel(
                        new String[]{
                                "Invoice ID",
                                "Patient ID",
                                "Fee",
                                "Tax",
                                "Total"
                        },
                        0
                );

        JTable invoiceTable =
                new JTable(invoiceModel);

        JScrollPane invoiceScroll =
                new JScrollPane(invoiceTable);

        invoiceScroll.setBounds(
                30,
                260,
                1100,
                350
        );

        billingPanel.add(invoiceIdLabel);
        billingPanel.add(invoiceIdField);

        billingPanel.add(invoicePatientLabel);
        billingPanel.add(invoicePatientField);

        billingPanel.add(feeLabel);
        billingPanel.add(feeField);

        billingPanel.add(generateInvoiceButton);
        billingPanel.add(paymentSummaryButton);
        billingPanel.add(pdfButton);

        billingPanel.add(invoiceScroll);

        JPanel reportsPanel =
                new JPanel();

        reportsPanel.setLayout(null);

        JButton dailyPatientsButton =
                new JButton("Daily Patients");

        dailyPatientsButton.setBounds(
                50,
                50,
                180,
                40
        );

        JButton revenueButton =
                new JButton("Revenue Report");

        revenueButton.setBounds(
                260,
                50,
                180,
                40
        );

        JButton doctorPerformanceButton =
                new JButton(
                        "Doctor Performance"
                );

        doctorPerformanceButton.setBounds(
                470,
                50,
                200,
                40
        );

        reportsPanel.add(
                dailyPatientsButton
        );

        reportsPanel.add(
                revenueButton
        );

        reportsPanel.add(
                doctorPerformanceButton
        );

        tabbedPane.addTab(
                "Patients",
                patientPanel
        );

        tabbedPane.addTab(
                "Doctors",
                doctorPanel
        );

        tabbedPane.addTab(
                "Appointments",
                appointmentPanel
        );

        tabbedPane.addTab(
                "Billing",
                billingPanel
        );

        tabbedPane.addTab(
                "Reports",
                reportsPanel
        );

        frame.add(tabbedPane);

        addPatientButton.addActionListener(e -> {

            try {

                String id =
                        patientIdField.getText().trim();

                String name =
                        patientNameField.getText().trim();

                int age =
                        Integer.parseInt(
                                ageField.getText().trim()
                        );

                String disease =
                        diseaseField.getText().trim();

                if (id.isEmpty()
                        || name.isEmpty()
                        || disease.isEmpty()) {

                    throw new Exception(
                            "All fields are required."
                    );
                }

                Patient patient =
                        new Patient(
                                id,
                                name,
                                age,
                                disease
                        );

                PatientDAO patientDAO =
                        new PatientDAO();

                patientDAO.addPatient(patient);

                patientModel.setRowCount(0);

                for (Patient p : patientDAO.getAllPatients()) {

                    patientModel.addRow(
                            new Object[]{

                                    p.getPatientId(),

                                    p.getPatientName(),

                                    p.getAge(),

                                    p.getDisease()

                            }
                    );
                }

                patientIdField.setText("");
                patientNameField.setText("");
                ageField.setText("");
                diseaseField.setText("");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage()
                );
            }
        });

        patientTable.getSelectionModel()
                .addListSelectionListener(e -> {

                    int row =
                            patientTable.getSelectedRow();

                    if (row != -1) {

                        patientIdField.setText(
                                patientModel
                                        .getValueAt(row, 0)
                                        .toString()
                        );

                        patientNameField.setText(
                                patientModel
                                        .getValueAt(row, 1)
                                        .toString()
                        );

                        ageField.setText(
                                patientModel
                                        .getValueAt(row, 2)
                                        .toString()
                        );

                        diseaseField.setText(
                                patientModel
                                        .getValueAt(row, 3)
                                        .toString()
                        );
                    }
                });

        searchPatientButton.addActionListener(e -> {

            String searchId =
                    patientSearchField.getText().trim();

            PatientDAO patientDAO =
                    new PatientDAO();

            Patient patient =
                    patientDAO.searchPatient(searchId);

            if (patient != null) {

                patientModel.setRowCount(0);

                patientModel.addRow(
                        new Object[]{

                                patient.getPatientId(),

                                patient.getPatientName(),

                                patient.getAge(),

                                patient.getDisease()

                        }
                );

            } else {

                JOptionPane.showMessageDialog(
                        frame,
                        "Patient not found."
                );
            }
        });

        updatePatientButton.addActionListener(e -> {

            try {

                int row =
                        patientTable.getSelectedRow();

                if (row == -1) {

                    throw new Exception(
                            "Select a patient first."
                    );
                }

                String name =
                        patientNameField.getText().trim();

                int age =
                        Integer.parseInt(
                                ageField.getText().trim()
                        );

                String disease =
                        diseaseField.getText().trim();

                String patientId =
                        patientIdField.getText().trim();

                Patient patient =
                        new Patient(
                                patientId,
                                name,
                                age,
                                disease
                        );

                PatientDAO patientDAO =
                        new PatientDAO();

                patientDAO.updatePatient(patient);

                patientModel.setRowCount(0);

                for (Patient p : patientDAO.getAllPatients()) {

                    patientModel.addRow(
                            new Object[]{

                                    p.getPatientId(),

                                    p.getPatientName(),

                                    p.getAge(),

                                    p.getDisease()

                            }
                    );
                }

                JOptionPane.showMessageDialog(
                        frame,
                        "Patient updated successfully."
                );

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage()
                );
            }
        });

        deletePatientButton.addActionListener(e -> {

            int row =
                    patientTable.getSelectedRow();

            if (row == -1) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Select a patient."
                );

                return;
            }

            String patientId =
                    patientModel
                            .getValueAt(row, 0)
                            .toString();

            PatientDAO patientDAO =
                    new PatientDAO();

            patientDAO.deletePatient(patientId);

            patientModel.setRowCount(0);

            for (Patient patient : patientDAO.getAllPatients()) {

                patientModel.addRow(
                        new Object[]{

                                patient.getPatientId(),

                                patient.getPatientName(),

                                patient.getAge(),

                                patient.getDisease()

                        }
                );
            }

            patientIdField.setText("");
            patientNameField.setText("");
            ageField.setText("");
            diseaseField.setText("");
        });

        addDoctorButton.addActionListener(e -> {

            try {

                String id =
                        doctorIdField.getText().trim();

                String name =
                        doctorNameField.getText().trim();

                String specialization =
                        specializationField.getText().trim();

                String schedule =
                        scheduleField.getText().trim();

                if (id.isEmpty()
                        || name.isEmpty()
                        || specialization.isEmpty()
                        || schedule.isEmpty()) {

                    throw new Exception(
                            "All fields are required."
                    );
                }

                Doctor doctor =
                        new Doctor(
                                id,
                                name,
                                specialization,
                                schedule
                        );

                DoctorDAO doctorDAO =
                        new DoctorDAO();

                doctorDAO.addDoctor(doctor);

                doctorModel.setRowCount(0);

                for (Doctor d : doctorDAO.getAllDoctors()) {

                    doctorModel.addRow(
                            new Object[]{

                                    d.getDoctorId(),

                                    d.getDoctorName(),

                                    d.getSpecialization(),

                                    d.getSchedule()

                            }
                    );
                }

                doctorIdField.setText("");
                doctorNameField.setText("");
                specializationField.setText("");
                scheduleField.setText("");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage()
                );
            }
        });

        doctorTable.getSelectionModel()
                .addListSelectionListener(e -> {

                    int row =
                            doctorTable.getSelectedRow();

                    if (row != -1) {

                        doctorIdField.setText(
                                doctorModel
                                        .getValueAt(row, 0)
                                        .toString()
                        );

                        doctorNameField.setText(
                                doctorModel
                                        .getValueAt(row, 1)
                                        .toString()
                        );

                        specializationField.setText(
                                doctorModel
                                        .getValueAt(row, 2)
                                        .toString()
                        );

                        scheduleField.setText(
                                doctorModel
                                        .getValueAt(row, 3)
                                        .toString()
                        );
                    }
                });

        updateScheduleButton.addActionListener(e -> {

            try {

                int row =
                        doctorTable.getSelectedRow();

                if (row == -1) {

                    throw new Exception(
                            "Select a doctor."
                    );
                }

                String doctorId =
                        doctorIdField.getText().trim();

                Doctor doctor =
                        new Doctor(
                                doctorId,
                                doctorNameField.getText().trim(),
                                specializationField.getText().trim(),
                                scheduleField.getText().trim()
                        );

                DoctorDAO doctorDAO =
                        new DoctorDAO();

                doctorDAO.updateDoctor(doctor);

                doctorModel.setRowCount(0);

                for (Doctor d : doctorDAO.getAllDoctors()) {

                    doctorModel.addRow(
                            new Object[]{

                                    d.getDoctorId(),

                                    d.getDoctorName(),

                                    d.getSpecialization(),

                                    d.getSchedule()

                            }
                    );
                }

                JOptionPane.showMessageDialog(
                        frame,
                        "Doctor updated successfully."
                );

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage()
                );
            }
        });

        searchDoctorButton.addActionListener(e -> {

            String doctorId =
                    doctorSearchField.getText().trim();

            DoctorDAO doctorDAO =
                    new DoctorDAO();

            Doctor doctor =
                    doctorDAO.searchDoctor(doctorId);

            if (doctor != null) {

                doctorModel.setRowCount(0);

                doctorModel.addRow(
                        new Object[]{

                                doctor.getDoctorId(),

                                doctor.getDoctorName(),

                                doctor.getSpecialization(),

                                doctor.getSchedule()

                        }
                );

            } else {

                JOptionPane.showMessageDialog(
                        frame,
                        "Doctor not found."
                );
            }
        });

        bookButton.addActionListener(e -> {

            try {

                String appointmentId =
                        appointmentIdField.getText().trim();

                String patientId =
                        appointmentPatientField.getText().trim();

                String doctorId =
                        appointmentDoctorField.getText().trim();

                String date =
                        dateField.getText().trim();

                if (appointmentId.isEmpty()
                        || patientId.isEmpty()
                        || doctorId.isEmpty()
                        || date.isEmpty()) {

                    throw new Exception(
                            "All fields are required."
                    );
                }

                PatientDAO patientDAO =
                        new PatientDAO();

                if (patientDAO.searchPatient(patientId) == null) {

                    throw new Exception(
                            "Patient not found."
                    );
                }

                DoctorDAO doctorDAO =
                        new DoctorDAO();

                if (doctorDAO.searchDoctor(doctorId) == null) {

                    throw new Exception(
                            "Doctor not found."
                    );
                }

                Appointment appointment =
                        new Appointment(
                                appointmentId,
                                patientId,
                                doctorId,
                                date
                        );

                AppointmentDAO appointmentDAO =
                        new AppointmentDAO();

                appointmentDAO.addAppointment(
                        appointment
                );

                appointmentModel.setRowCount(0);

                for (Appointment a :
                        appointmentDAO.getAllAppointments()) {

                    appointmentModel.addRow(
                            new Object[]{

                                    a.getAppointmentId(),

                                    a.getPatientId(),

                                    a.getDoctorId(),

                                    a.getAppointmentDate()

                            }
                    );
                }

                appointmentIdField.setText("");
                appointmentPatientField.setText("");
                appointmentDoctorField.setText("");
                dateField.setText("");

                JOptionPane.showMessageDialog(
                        frame,
                        "Appointment booked successfully."
                );

                NotificationService.sendNotification(
                        patientId
                );

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage()
                );
            }
        });

        appointmentTable.getSelectionModel()
                .addListSelectionListener(e -> {

                    int row =
                            appointmentTable.getSelectedRow();

                    if (row != -1) {

                        appointmentIdField.setText(
                                appointmentModel
                                        .getValueAt(row, 0)
                                        .toString()
                        );

                        appointmentPatientField.setText(
                                appointmentModel
                                        .getValueAt(row, 1)
                                        .toString()
                        );

                        appointmentDoctorField.setText(
                                appointmentModel
                                        .getValueAt(row, 2)
                                        .toString()
                        );

                        dateField.setText(
                                appointmentModel
                                        .getValueAt(row, 3)
                                        .toString()
                        );
                    }
                });

        cancelButton.addActionListener(e -> {

            try {

                int row =
                        appointmentTable.getSelectedRow();

                if (row == -1) {

                    throw new Exception(
                            "Select an appointment."
                    );
                }

                String appointmentId =
                        appointmentModel
                                .getValueAt(row, 0)
                                .toString();

                AppointmentDAO appointmentDAO =
                        new AppointmentDAO();

                appointmentDAO.deleteAppointment(appointmentId);

                appointmentModel.setRowCount(0);

                for (Appointment appointment :
                        appointmentDAO.getAllAppointments()) {

                    appointmentModel.addRow(
                            new Object[]{

                                    appointment.getAppointmentId(),

                                    appointment.getPatientId(),

                                    appointment.getDoctorId(),

                                    appointment.getAppointmentDate()

                            }
                    );
                }

                appointmentIdField.setText("");
                appointmentPatientField.setText("");
                appointmentDoctorField.setText("");
                dateField.setText("");

                JOptionPane.showMessageDialog(
                        frame,
                        "Appointment cancelled."
                );

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage()
                );
            }
        });

        invoiceTable.getSelectionModel()
                .addListSelectionListener(e -> {

                    int row =
                            invoiceTable.getSelectedRow();

                    if (row != -1) {

                        invoiceIdField.setText(
                                invoiceModel
                                        .getValueAt(row, 0)
                                        .toString()
                        );

                        invoicePatientField.setText(
                                invoiceModel
                                        .getValueAt(row, 1)
                                        .toString()
                        );

                        feeField.setText(
                                invoiceModel
                                        .getValueAt(row, 2)
                                        .toString()
                        );
                    }
                });

        generateInvoiceButton.addActionListener(e -> {

            try {

                String invoiceId =
                        invoiceIdField.getText().trim();

                String patientId =
                        invoicePatientField.getText().trim();

                double fee =
                        Double.parseDouble(
                                feeField.getText().trim()
                        );

                PatientDAO patientDAO =
                        new PatientDAO();

                if (patientDAO.searchPatient(patientId) == null) {

                    throw new Exception(
                            "Patient not found."
                    );
                }

                Invoice invoice =
                        new Invoice(
                                invoiceId,
                                patientId,
                                fee
                        );

                invoiceDAO.addInvoice(invoice);

                invoiceModel.setRowCount(0);

                for (Invoice inv : invoiceDAO.getAllInvoices()) {

                    invoiceModel.addRow(
                            new Object[]{

                                    inv.getInvoiceId(),

                                    inv.getPatientId(),

                                    inv.getConsultationFee(),

                                    inv.getTax(),

                                    inv.getTotalAmount()

                            }
                    );
                }

                invoiceIdField.setText(
                        invoiceDAO.getNextInvoiceId()
                );
                invoicePatientField.setText("");
                feeField.setText("");

                JOptionPane.showMessageDialog(
                        frame,
                        "Invoice generated successfully."
                );

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage()
                );
            }
        });

        paymentSummaryButton.addActionListener(e -> {

            try {

                int row =
                        invoiceTable.getSelectedRow();

                if (row == -1) {

                    throw new Exception(
                            "Select an invoice."
                    );
                }

                String invoiceId =
                        invoiceModel
                                .getValueAt(row, 0)
                                .toString();

                Invoice invoice =
                        invoiceDAO.searchInvoice(invoiceId);

                if (invoice != null) {

                    JOptionPane.showMessageDialog(
                            frame,
                            "Invoice ID: "
                                    + invoice.getInvoiceId()
                                    + "\nPatient ID: "
                                    + invoice.getPatientId()
                                    + "\nFee: ₹"
                                    + invoice.getConsultationFee()
                                    + "\nTax: ₹"
                                    + invoice.getTax()
                                    + "\nTotal Amount: ₹"
                                    + invoice.getTotalAmount()
                    );
                }

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage()
                );
            }
        });

        dailyPatientsButton.addActionListener(e -> {

            JOptionPane.showMessageDialog(
                    frame,
                    "Total Registered Patients: "
                            + patients.size()
            );
        });

        revenueButton.addActionListener(e -> {

            double totalRevenue = 0;

            for (Invoice invoice : invoices) {

                totalRevenue +=
                        invoice.getTotalAmount();
            }

            JOptionPane.showMessageDialog(
                    frame,
                    "Total Revenue: ₹"
                            + totalRevenue
            );
        });

        doctorPerformanceButton.addActionListener(e -> {

            StringBuilder report =
                    new StringBuilder();

            for (Doctor doctor : doctors) {

                int count = 0;

                for (Appointment appointment
                        : appointments) {

                    if (appointment
                            .getDoctorId()
                            .equals(
                                    doctor.getDoctorId()
                            )) {

                        count++;
                    }
                }

                report.append(
                        doctor.getDoctorName()
                );

                report.append(
                        " -> "
                );

                report.append(count);

                report.append(
                        " Appointments\n"
                );
            }

            JOptionPane.showMessageDialog(
                    frame,
                    report.toString()
            );
        });

        pdfButton.addActionListener(e -> {

            try {

                int row =
                        invoiceTable.getSelectedRow();

                if (row == -1) {

                    throw new Exception(
                            "Select an invoice first."
                    );
                }

                String invoiceId =
                        invoiceModel
                                .getValueAt(row, 0)
                                .toString();

                Invoice selectedInvoice =
                        invoiceDAO.searchInvoice(invoiceId);

                if (selectedInvoice == null) {

                    throw new Exception(
                            "Invoice not found."
                    );
                }

                Document document =
                        new Document();

                PdfWriter.getInstance(
                        document,
                        new FileOutputStream(
                                "Invoice_"
                                        + invoiceId
                                        + ".pdf"
                        )
                );

                document.open();

                document.add(
                        new Paragraph(
                                "Hospital Management System"
                        )
                );

                document.add(
                        new Paragraph(" ")
                );

                document.add(
                        new Paragraph(
                                "Invoice ID: "
                                        + selectedInvoice
                                        .getInvoiceId()
                        )
                );

                document.add(
                        new Paragraph(
                                "Patient ID: "
                                        + selectedInvoice
                                        .getPatientId()
                        )
                );

                document.add(
                        new Paragraph(
                                "Consultation Fee: ₹"
                                        + selectedInvoice
                                        .getConsultationFee()
                        )
                );

                document.add(
                        new Paragraph(
                                "Tax: ₹"
                                        + selectedInvoice
                                        .getTax()
                        )
                );

                document.add(
                        new Paragraph(
                                "Total Amount: ₹"
                                        + selectedInvoice
                                        .getTotalAmount()
                        )
                );

                document.close();

                JOptionPane.showMessageDialog(
                        frame,
                        "PDF Generated Successfully!"
                );

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage()
                );
            }
        });

        frame.setVisible(true);
    }
}