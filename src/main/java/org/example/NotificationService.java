package org.example;

import javax.swing.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class NotificationService {

    private static final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    public static void sendNotification(String patientId) {

        executor.execute(() -> {

            try {

                System.out.println(
                        "Sending notification to "
                                + patientId
                );

                Thread.sleep(3000);

                SwingUtilities.invokeLater(() ->

                        JOptionPane.showMessageDialog(
                                null,
                                "Appointment confirmation sent to Patient "
                                        + patientId
                        )

                );

            } catch (Exception e) {

                e.printStackTrace();
            }

        });
    }
}