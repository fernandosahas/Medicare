package gui;

import model.Bill;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class BillingForm extends JFrame {
    private JTextField txtServices, txtCharges;
    private JButton btnGenerate;

    public BillingForm() {
        setTitle("Billing Form");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.add(new JLabel("Services (comma-separated):")); txtServices = new JTextField(); panel.add(txtServices);
        panel.add(new JLabel("Charges (comma-separated):")); txtCharges = new JTextField(); panel.add(txtCharges);
        btnGenerate = new JButton("Generate Bill"); panel.add(btnGenerate);
        getContentPane().add(panel);

        btnGenerate.addActionListener(e -> {
            try {
                String[] services = txtServices.getText().split(",");
                String[] chargesStr = txtCharges.getText().split(",");
                List<Double> charges = new ArrayList<>();
                for (String c : chargesStr) charges.add(Double.parseDouble(c.trim()));
                Bill bill = new Bill(List.of(services), charges);
                JOptionPane.showMessageDialog(null, "Total Bill: $" + bill.getTotal());
                bill.processPayment();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        });
    }
}
