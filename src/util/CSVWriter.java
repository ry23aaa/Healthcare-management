package util;

import model.Appointment;
import model.Patient;
import model.Prescription;

import java.io.FileWriter;
import java.io.IOException;

public class CSVWriter {

    // ---------- GENERIC WRITER (MAIN METHOD) ----------
    public static void write(String filePath, String[] data) {

        try (FileWriter fw = new FileWriter(filePath, true)) {

            fw.append("\n");

            for (int i = 0; i < data.length; i++) {
                fw.append(data[i]);
                if (i < data.length - 1) {
                    fw.append(",");
                }
            }

        } catch (IOException e) {
            System.out.println("Error writing to file: " + filePath);
        }
    }

    // =================================================
    // BACKWARD-COMPATIBILITY METHODS (VERY IMPORTANT)
    // =================================================

    // --- For Appointment ---
    public static void appendAppointment(String filePath, Appointment a) {
        write(filePath, new String[]{
                a.getPatientId(),
                a.getDoctor(),
                a.getDate(),
                a.getTime(),
                a.getStatus()
        });
    }

    // --- For Patient ---
    public static void appendPatient(String filePath, Patient p) {
        write(filePath, new String[]{
                p.getId(),
                p.getName(),
                p.getAge(),
                p.getGender(),
                p.getContact()
        });
    }

    // --- For Prescription ---
    public static void appendPrescription(String filePath, Prescription p) {
        write(filePath, new String[]{
                p.getPrescriptionId(),
                p.getPatientId(),
                p.getMedicine(),
                p.getDosage(),
                p.getStatus()
        });
    }
}
