package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


public class DoctorDAO {

    public void addDoctor(Doctor doctor) {

        String sql = """
                INSERT INTO Doctors
                (
                    doctor_id,
                    doctor_name,
                    specialization,
                    schedule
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
                    doctor.getDoctorId()
            );

            preparedStatement.setString(
                    2,
                    doctor.getDoctorName()
            );

            preparedStatement.setString(
                    3,
                    doctor.getSpecialization()
            );

            preparedStatement.setString(
                    4,
                    doctor.getSchedule()
            );

            preparedStatement.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public List<Doctor> getAllDoctors() {

        List<Doctor> doctors =
                new ArrayList<>();

        String sql =
                "SELECT * FROM Doctors";

        try (

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql);

                ResultSet resultSet =
                        preparedStatement.executeQuery()

        ) {

            while (resultSet.next()) {

                Doctor doctor =
                        new Doctor(

                                resultSet.getString("doctor_id"),

                                resultSet.getString("doctor_name"),

                                resultSet.getString("specialization"),

                                resultSet.getString("schedule")
                        );

                doctors.add(doctor);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return doctors;
    }

    public Doctor searchDoctor(String doctorId) {

        String sql =
                "SELECT * FROM Doctors WHERE doctor_id = ?";

        try (

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)

        ) {

            preparedStatement.setString(
                    1,
                    doctorId
            );

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            if (resultSet.next()) {

                return new Doctor(

                        resultSet.getString("doctor_id"),

                        resultSet.getString("doctor_name"),

                        resultSet.getString("specialization"),

                        resultSet.getString("schedule")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    public void updateDoctor(Doctor doctor) {

        String sql = """
                UPDATE Doctors
                SET
                    doctor_name = ?,
                    specialization = ?,
                    schedule = ?
                WHERE doctor_id = ?
                """;

        try (

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)

        ) {

            preparedStatement.setString(
                    1,
                    doctor.getDoctorName()
            );

            preparedStatement.setString(
                    2,
                    doctor.getSpecialization()
            );

            preparedStatement.setString(
                    3,
                    doctor.getSchedule()
            );

            preparedStatement.setString(
                    4,
                    doctor.getDoctorId()
            );

            preparedStatement.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void deleteDoctor(String doctorId) {

        String sql =
                "DELETE FROM Doctors WHERE doctor_id = ?";

        try (

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)

        ) {

            preparedStatement.setString(
                    1,
                    doctorId
            );

            preparedStatement.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}