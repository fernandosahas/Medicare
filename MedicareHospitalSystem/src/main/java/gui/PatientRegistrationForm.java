package gui;

import model.Patient;
import util.FileUtil;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PatientRegistrationForm extends JFrame {
    private JTextField txtName, txtDOB, txtGender, txtContact, txtEmail, txtPatientID, txtBloodGroup, txtAllergies;
    private JButton btnSave;

    public PatientRegistrationForm() {
        setTitle("Patient Registration");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(9, 2, 10, 10));
        panel.add(new JLabel("Name:")); txtName = new JTextField(); panel.add(txtName);
        panel.add(new JLabel("DOB:")); txtDOB = new JTextField(); panel.add(txtDOB);
        panel.add(new JLabel("Gender:")); txtGender = new JTextField(); panel.add(txtGender);
        panel.add(new JLabel("Contact:")); txtContact = new JTextField(); panel.add(txtContact);
        panel.add(new JLabel("Email:")); txtEmail = new JTextField(); panel.add(txtEmail);
        panel.add(new JLabel("Patient ID:")); txtPatientID = new JTextField(); panel.add(txtPatientID);
        panel.add(new JLabel("Blood Group:")); txtBloodGroup = new JTextField(); panel.add(txtBloodGroup);
        panel.add(new JLabel("Allergies:")); txtAllergies = new JTextField(); panel.add(txtAllergies);

        btnSave = new JButton("Save Patient"); panel.add(btnSave);
        getContentPane().add(panel);

        btnSave.addActionListener(e -> savePatient());
    }

    private void savePatient() {
        if (txtName.getText().isEmpty() || txtPatientID.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Name and Patient ID cannot be empty"); return;
        }
        Patient patient = new Patient(txtName.getText(), txtDOB.getText(), txtGender.getText(),
                txtContact.getText(), txtEmail.getText(), txtPatientID.getText(),
                txtBloodGroup.getText(), txtAllergies.getText());
        List<Patient> patients = FileUtil.readFromFile("patients.dat");
        patients.add(patient);
        FileUtil.writeToFile(patients, "patients.dat");
        JOptionPane.showMessageDialog(null, "Patient saved successfully!");
    }
}
