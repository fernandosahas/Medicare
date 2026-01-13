package model;

import java.io.Serializable;

public class MedicalRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private String symptoms;
    private String diagnosis;
    private String prescription;

    public MedicalRecord(String symptoms, String diagnosis, String prescription) {
        this.symptoms = symptoms;
        this.diagnosis = diagnosis;
        this.prescription = prescription;
    }

    public void createRecord() {
        System.out.println("Medical record created.");
    }

    public String generateSummary() {
        return "Symptoms: " + symptoms + ", Diagnosis: " + diagnosis + ", Prescription: " + prescription;
    }
}
