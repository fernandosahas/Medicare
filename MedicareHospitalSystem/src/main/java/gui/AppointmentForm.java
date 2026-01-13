package gui;

import model.Appointment;
import util.FileUtil;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class AppointmentForm extends JFrame {
    private JTextField txtID, txtDate, txtTime;
    private JButton btnSchedule;

    public AppointmentForm() {
        setTitle("Appointment Form");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.add(new JLabel("Appointment ID:")); txtID = new JTextField(); panel.add(txtID);
        panel.add(new JLabel("Date (YYYY-MM-DD):")); txtDate = new JTextField(); panel.add(txtDate);
        panel.add(new JLabel("Time (HH:MM):")); txtTime = new JTextField(); panel.add(txtTime);
        btnSchedule = new JButton("Schedule Appointment"); panel.add(btnSchedule);
        getContentPane().add(panel);

        btnSchedule.addActionListener(e -> {
            try {
                Appointment appt = new Appointment(txtID.getText(),
                        LocalDate.parse(txtDate.getText()),
                        LocalTime.parse(txtTime.getText()));
                List<Appointment> appts = FileUtil.readFromFile("appointments.dat");
                appts.add(appt);
                FileUtil.writeToFile(appts, "appointments.dat");
                JOptionPane.showMessageDialog(null, "Appointment Scheduled!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        });
    }
}
