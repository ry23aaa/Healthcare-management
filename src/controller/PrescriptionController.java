package controller;

import model.Prescription;
import util.CSVReader;
import util.CSVWriter;

import java.util.ArrayList;
import java.util.List;

public class PrescriptionController {

    private static final String FILE_PATH = "data/prescriptions.csv";

    // GET ALL PRESCRIPTIONS 
    public List<Prescription> getAllPrescriptions() {

        List<Prescription> prescriptions = new ArrayList<>();
        List<String[]> rows = CSVReader.read(FILE_PATH);

        for (String[] row : rows) {
            // CSV order: prescriptionId, patientId, medicine, dosage, status
            if (row.length >= 5) {
                prescriptions.add(
                    new Prescription(
                        row[0],
                        row[1],
                        row[2],
                        row[3],
                        row[4]
                    )
                );
            }
        }
        return prescriptions;
    }

    // ADD PRESCRIPTION 
    public void addPrescription(Prescription prescription) {

        String[] data = {
            prescription.getPrescriptionId(),
            prescription.getPatientId(),
            prescription.getMedicine(),
            prescription.getDosage(),
            prescription.getStatus()
        };

        CSVWriter.write(FILE_PATH, data);
    }
}
