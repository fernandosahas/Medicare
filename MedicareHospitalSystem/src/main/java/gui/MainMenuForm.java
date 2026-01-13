package gui;

import javax.swing.*;
import java.awt.*;

public class MainMenuForm extends JFrame {
    public MainMenuForm() {
        setTitle("Medicare Hospital System - Main Menu");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));

        JButton btnPatient = new JButton("Patient Registration");
        JButton btnAppointment = new JButton("Schedule Appointment");
        JButton btnBilling = new JButton("Billing");
        JButton btnExit = new JButton("Exit");

        panel.add(btnPatient); panel.add(btnAppointment); panel.add(btnBilling); panel.add(btnExit);
        getContentPane().add(panel);

        btnPatient.addActionListener(e -> new PatientRegistrationForm().setVisible(true));
        btnAppointment.addActionListener(e -> new AppointmentForm().setVisible(true));
        btnBilling.addActionListener(e -> new BillingForm().setVisible(true));
        btnExit.addActionListener(e -> System.exit(0));
    }
}
