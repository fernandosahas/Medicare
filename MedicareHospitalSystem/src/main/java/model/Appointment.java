package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment implements Serializable {
    private static final long serialVersionUID = 1L;

    private String appointmentID;
    private LocalDate date;
    private LocalTime time;
    private String status;

    public Appointment(String appointmentID, LocalDate date, LocalTime time) {
        this.appointmentID = appointmentID;
        this.date = date;
        this.time = time;
        this.status = "Scheduled";
    }

    public void scheduleAppointment() {
        this.status = "Scheduled";
    }

    public void cancelAppointment() {
        this.status = "Cancelled";
    }

    public LocalDate getDate() {
        return date;
    }
}
