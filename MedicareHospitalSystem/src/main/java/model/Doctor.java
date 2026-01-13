package model;

import java.io.Serializable;

public class Doctor extends MedicalStaff implements Serializable {
    private static final long serialVersionUID = 1L;

    private String specialization;
    private double consultationFee;

    public Doctor(String name, String dob, String gender, String contact, String email,
                  String staffID, String department, double salary,
                  String specialization, double consultationFee) {
        super(name, dob, gender, contact, email, staffID, department, salary);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    public void diagnosePatient(Patient patient) {
        System.out.println("Doctor " + name + " is diagnosing patient " + patient.getPatientID());
    }

    public void scheduleAppointment(Appointment appointment) {
        System.out.println("Appointment scheduled on " + appointment.getDate());
    }

    @Override
    public void performDuties() {
        System.out.println("Doctor performing medical duties");
    }
}
