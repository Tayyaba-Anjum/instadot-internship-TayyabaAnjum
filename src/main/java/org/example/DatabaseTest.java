package org.example;

public class DatabaseTest {

    public static void main(String[] args) {

        DatabaseInitializer.initializeDatabase();

        Patient patient =
                new Patient(
                        "P101",
                        "Tayyaba",
                        20,
                        "Fever"
                );

        PatientDAO patientDAO =
                new PatientDAO();

        patientDAO.displayAllPatients();

    }
}