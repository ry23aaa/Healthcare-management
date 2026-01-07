package controller;

import model.Appointment;
import util.CSVReader;
import util.CSVWriter;

import java.util.ArrayList;
import java.util.List;

public class AppointmentController {

    private static final String FILE_PATH = "data/appointments.csv";

    public List<Appointment> getAllAppointments() {

        List<Appointment> appointments = new ArrayList<>();
        List<String[]> rows = CSVReader.read(FILE_PATH);

        for (String[] r : rows) {
            if (r.length >= 5) {
                appointments.add(
                    new Appointment(
                        r[0], r[1], r[2], r[3], r[4]
                    )
                );
            }
        }
        return appointments;
    }

    public void addAppointment(Appointment appointment) {
        
        CSVWriter.appendAppointment(FILE_PATH, appointment);
    }
}
