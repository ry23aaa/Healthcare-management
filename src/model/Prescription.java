package model;

public class Prescription {

    private String prescriptionId;
    private String patientId;
    private String medicine;
    private String dosage;
    private String status;

    public Prescription(String prescriptionId, String patientId,
                        String medicine, String dosage, String status) {
        this.prescriptionId = prescriptionId;
        this.patientId = patientId;
        this.medicine = medicine;
        this.dosage = dosage;
        this.status = status;
    }

    public Prescription(String text, String text0, String text1, String text2) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public String getPrescriptionId() { return prescriptionId; }
    public String getPatientId() { return patientId; }
    public String getMedicine() { return medicine; }
    public String getDosage() { return dosage; }
    public String getStatus() { return status; }
}
