package controller;

import model.Patient;
import util.CSVReader;
import util.CSVWriter;

import java.util.ArrayList;
import java.util.List;

public class PatientController {

    private static final String FILE_PATH = "data/patients.csv";

    // GET ALL PATIENTS 
    public List<Patient> getAllPatients() {

        List<Patient> patients = new ArrayList<>();
        List<String[]> rows = CSVReader.read(FILE_PATH);

        for (String[] row : rows) {
            // CSV: id, name, age, gender, contact
            if (row.length >= 5) {
                patients.add(
                    new Patient(
                        row[0],
                        row[1],
                        row[2],
                        row[3],
                        row[4]
                    )
                );
            }
        }
        return patients;
    }

    // ADD PATIENT 
    public void addPatient(Patient patient) {

        String[] data = {
            patient.getId(),
            patient.getName(),
            patient.getAge(),
            patient.getGender(),
            patient.getContact()
        };

        CSVWriter.write(FILE_PATH, data);
    }
}
