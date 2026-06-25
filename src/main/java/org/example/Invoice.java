package org.example;

public class Invoice {

    private String invoiceId;
    private String patientId;
    private double consultationFee;
    private double tax;
    private double totalAmount;

    public Invoice(String invoiceId,
                   String patientId,
                   double consultationFee) {

        this.invoiceId = invoiceId;
        this.patientId = patientId;
        this.consultationFee = consultationFee;

        this.tax = consultationFee * 0.18;
        this.totalAmount =
                consultationFee + tax;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public String getPatientId() {
        return patientId;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public double getTax() {
        return tax;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}