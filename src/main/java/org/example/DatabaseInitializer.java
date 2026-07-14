package org.example;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void initializeDatabase() {

        try (
                Connection connection =
                        DatabaseConnection.getConnection();

                Statement statement =
                        connection.createStatement()
        ) {

            String patientTable = """
                    CREATE TABLE IF NOT EXISTS Patients (

                        patient_id TEXT PRIMARY KEY,

                        patient_name TEXT NOT NULL,

                        age INTEGER NOT NULL,

                        disease TEXT NOT NULL

                    );
                    """;

            statement.execute(patientTable);

            System.out.println(
                    "Patients table created successfully."
            );

            String doctorTable = """
        CREATE TABLE IF NOT EXISTS Doctors (

            doctor_id TEXT PRIMARY KEY,

            doctor_name TEXT NOT NULL,

            specialization TEXT NOT NULL,

            schedule TEXT NOT NULL

        );
        """;

            statement.execute(doctorTable);

            System.out.println(
                    "Doctors table created successfully."
            );

            String appointmentTable = """
        CREATE TABLE IF NOT EXISTS Appointments (

            appointment_id TEXT PRIMARY KEY,

            patient_id TEXT NOT NULL,

            doctor_id TEXT NOT NULL,

            appointment_date TEXT NOT NULL,

            FOREIGN KEY(patient_id)
                REFERENCES Patients(patient_id),

            FOREIGN KEY(doctor_id)
                REFERENCES Doctors(doctor_id)

        );
        """;

            statement.execute(appointmentTable);

            System.out.println(
                    "Appointments table created successfully."
            );

            String invoiceTable = """
        CREATE TABLE IF NOT EXISTS Invoices (

            invoice_id INTEGER PRIMARY KEY AUTOINCREMENT,

            patient_id TEXT NOT NULL,

            consultation_fee REAL NOT NULL,

            tax REAL NOT NULL,

            total_amount REAL NOT NULL,

            FOREIGN KEY(patient_id)
                REFERENCES Patients(patient_id)

        );
        """;

            statement.execute(invoiceTable);

            System.out.println(
                    "Invoices table created successfully."
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}