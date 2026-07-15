package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


public class PatientDAO {

    public void addPatient(Patient patient) {

        String sql = """
                INSERT INTO Patients
                (
                    patient_id,
                    patient_name,
                    age,
                    disease
                )
                VALUES
                (
                    ?, ?, ?, ?
                )
                """;

        try (

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)

        ) {

            preparedStatement.setString(
                    1,
                    patient.getPatientId()
            );

            preparedStatement.setString(
                    2,
                    patient.getPatientName()
            );

            preparedStatement.setInt(
                    3,
                    patient.getAge()
            );

            preparedStatement.setString(
                    4,
                    patient.getDisease()
            );

            preparedStatement.executeUpdate();

            System.out.println(
                    "Patient added successfully."
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void displayAllPatients() {

        String sql =
                "SELECT * FROM Patients";

        try (

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql);

                ResultSet resultSet =
                        preparedStatement.executeQuery()

        ) {

            while (resultSet.next()) {

                System.out.println(
                        resultSet.getString("patient_id")
                                + " | "
                                + resultSet.getString("patient_name")
                                + " | "
                                + resultSet.getInt("age")
                                + " | "
                                + resultSet.getString("disease")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public List<Patient> getAllPatients() {

        List<Patient> patients =
                new ArrayList<>();

        String sql =
                "SELECT * FROM Patients";

        try (

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql);

                ResultSet resultSet =
                        preparedStatement.executeQuery()

        ) {

            while (resultSet.next()) {

                Patient patient =
                        new Patient(

                                resultSet.getString("patient_id"),

                                resultSet.getString("patient_name"),

                                resultSet.getInt("age"),

                                resultSet.getString("disease")
                        );

                patients.add(patient);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return patients;
    }

    public Patient searchPatient(String patientId) {

        String sql =
                "SELECT * FROM Patients WHERE patient_id = ?";

        try (

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)

        ) {

            preparedStatement.setString(
                    1,
                    patientId
            );

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            if (resultSet.next()) {

                return new Patient(

                        resultSet.getString("patient_id"),

                        resultSet.getString("patient_name"),

                        resultSet.getInt("age"),

                        resultSet.getString("disease")

                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    public void updatePatient(Patient patient) {

        String sql = """
            UPDATE Patients
            SET
                patient_name = ?,
                age = ?,
                disease = ?
            WHERE patient_id = ?
            """;

        try (

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)

        ) {

            preparedStatement.setString(
                    1,
                    patient.getPatientName()
            );

            preparedStatement.setInt(
                    2,
                    patient.getAge()
            );

            preparedStatement.setString(
                    3,
                    patient.getDisease()
            );

            preparedStatement.setString(
                    4,
                    patient.getPatientId()
            );

            preparedStatement.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void deletePatient(String patientId) {

        String sql =
                "DELETE FROM Patients WHERE patient_id = ?";

        try (

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)

        ) {

            preparedStatement.setString(
                    1,
                    patientId
            );

            preparedStatement.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}