package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class InvoiceDAO {

    public void addInvoice(Invoice invoice) {

        String sql = """
                INSERT INTO Invoices
                (
                    invoice_id,
                    patient_id,
                    consultation_fee,
                    tax,
                    total_amount
                )
                VALUES (?, ?, ?, ?, ?)
                """;

        try (

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)

        ) {

            preparedStatement.setString(
                    1,
                    invoice.getInvoiceId()
            );

            preparedStatement.setString(
                    2,
                    invoice.getPatientId()
            );

            preparedStatement.setDouble(
                    3,
                    invoice.getConsultationFee()
            );

            preparedStatement.setDouble(
                    4,
                    invoice.getTax()
            );

            preparedStatement.setDouble(
                    5,
                    invoice.getTotalAmount()
            );

            preparedStatement.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public java.util.List<Invoice> getAllInvoices() {

        java.util.List<Invoice> invoices =
                new java.util.ArrayList<>();

        String sql =
                "SELECT * FROM Invoices";

        try (

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql);

                java.sql.ResultSet resultSet =
                        preparedStatement.executeQuery()

        ) {

            while (resultSet.next()) {

                Invoice invoice =
                        new Invoice(

                                resultSet.getString("invoice_id"),

                                resultSet.getString("patient_id"),

                                resultSet.getDouble("consultation_fee")

                        );

                invoices.add(invoice);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return invoices;
    }

    public String getNextInvoiceId() {

        String sql =
                "SELECT COUNT(*) FROM Invoices";

        try (

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql);

                ResultSet resultSet =
                        preparedStatement.executeQuery()

        ) {

            if (resultSet.next()) {

                int count =
                        resultSet.getInt(1);

                return "INV" + (count + 1);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return "INV1";
    }

    public Invoice searchInvoice(String invoiceId) {

        String sql =
                "SELECT * FROM Invoices WHERE invoice_id = ?";

        try (

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql)

        ) {

            preparedStatement.setString(
                    1,
                    invoiceId
            );

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            if (resultSet.next()) {

                return new Invoice(

                        resultSet.getString("invoice_id"),

                        resultSet.getString("patient_id"),

                        resultSet.getDouble("consultation_fee")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }
}