package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAO {

    public void addAppointment(Appointment appointment) {

        String sql = """
                INSERT INTO Appointments
                (
                    appointment_id,
                    patient_id,
                    doctor_id,
                    appointment_date
                )
                VALUES (?, ?, ?, ?)
                """;

        try (

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)

        ) {

            preparedStatement.setString(
                    1,
                    appointment.getAppointmentId()
            );

            preparedStatement.setString(
                    2,
                    appointment.getPatientId()
            );

            preparedStatement.setString(
                    3,
                    appointment.getDoctorId()
            );

            preparedStatement.setString(
                    4,
                    appointment.getAppointmentDate()
            );

            preparedStatement.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public List<Appointment> getAllAppointments() {

        List<Appointment> appointments =
                new ArrayList<>();

        String sql =
                "SELECT * FROM Appointments";

        try (

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql);

                ResultSet resultSet =
                        preparedStatement.executeQuery()

        ) {

            while (resultSet.next()) {

                appointments.add(

                        new Appointment(

                                resultSet.getString("appointment_id"),

                                resultSet.getString("patient_id"),

                                resultSet.getString("doctor_id"),

                                resultSet.getString("appointment_date")
                        )
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return appointments;
    }

    public void deleteAppointment(String appointmentId) {

        String sql =
                "DELETE FROM Appointments WHERE appointment_id = ?";

        try (

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)

        ) {

            preparedStatement.setString(
                    1,
                    appointmentId
            );

            preparedStatement.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}