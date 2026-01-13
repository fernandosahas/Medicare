package model;

import java.io.Serializable;

public abstract class MedicalStaff extends Person implements Serializable {
    private static final long serialVersionUID = 1L;

    protected String staffID;
    protected String department;
    protected double salary;

    public MedicalStaff(String name, String dob, String gender, String contact, String email,
                        String staffID, String department, double salary) {
        super(name, dob, gender, contact, email);
        this.staffID = staffID;
        this.department = department;
        this.salary = salary;
    }

    public abstract void performDuties();
}
