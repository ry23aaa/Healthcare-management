package model;

public class Appointment {

    private final String patientId;
    private final String doctor;
    private final String date;
    private final String time;
    private final String status;

    public Appointment(String patientId, String doctor, String date, String time, String status) {
        this.patientId = patientId;
        this.doctor = doctor;
        this.date = date;
        this.time = time;
        this.status = status;
    }

    public String getPatientId() { return patientId; }
    public String getDoctor() { return doctor; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getStatus() { return status; }
}
