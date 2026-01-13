package model;

public class Administrator {
    private String adminID;
    private String accessLevel;

    public Administrator(String adminID, String accessLevel) {
        this.adminID = adminID;
        this.accessLevel = accessLevel;
    }

    public boolean login(String username, String password) {
        // Simplified example
        return username.equals("admin") && password.equals("1234");
    }

    public void registerPatient(Patient patient) {
        patient.registerPatient();
    }

    public void processPayment(Bill bill) {
        bill.processPayment();
    }
}
