package model;

import java.io.Serializable;

public class Patient extends Person implements Serializable {
    private static final long serialVersionUID = 1L;

    private String patientID;
    private String bloodGroup;
    private String allergies;

    public Patient(String name, String dob, String gender, String contact, String email,
                   String patientID, String bloodGroup, String allergies) {
        super(name, dob, gender, contact, email);
        this.patientID = patientID;
        this.bloodGroup = bloodGroup;
        this.allergies = allergies;
    }

    public void registerPatient() {
        System.out.println("Patient " + name + " registered successfully.");
    }

    public String getMedicalHistory() {
        return "Patient ID: " + patientID + ", Blood Group: " + bloodGroup + ", Allergies: " + allergies;
    }

    public String getPatientID() {
        return patientID;
    }
}
