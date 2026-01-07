package view;

import controller.*;
import model.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MainDashboard extends JFrame {

    public MainDashboard() {
        initUI();
    }

    private void initUI() {

        setTitle("Healthcare Management System");
        setSize(750, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

      
        JLabel heading = new JLabel(
                "Welcome to Healthcare Management System",
                SwingConstants.CENTER
        );
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        mainPanel.add(heading, BorderLayout.NORTH);

     
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 30, 0));

     
        JPanel addPanel = new JPanel(new GridLayout(3, 1, 15, 15));
        addPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(),
                "Add",
                javax.swing.border.TitledBorder.CENTER,
                javax.swing.border.TitledBorder.TOP
        ));

        JButton addPatientBtn = new JButton("Add Patient");
        addPatientBtn.addActionListener(this::addPatient);

        JButton addAppointmentBtn = new JButton("Add Appointment");
        addAppointmentBtn.addActionListener(this::addAppointment);

        JButton addPrescriptionBtn = new JButton("Add Prescription");
        addPrescriptionBtn.addActionListener(this::addPrescription);

        addPanel.add(addPatientBtn);
        addPanel.add(addAppointmentBtn);
        addPanel.add(addPrescriptionBtn);

        // VIEW PANEL 
        JPanel viewPanel = new JPanel(new GridLayout(7, 1, 12, 12));
        viewPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(),
                "View",
                javax.swing.border.TitledBorder.CENTER,
                javax.swing.border.TitledBorder.TOP
        ));

        viewPanel.add(createViewButton(
                "View Patients",
                "Patients",
                new String[]{"ID", "Name", "Age", "Gender", "Contact"},
                "data/patients.csv"
        ));

        viewPanel.add(createViewButton(
                "View Appointments",
                "Appointments",
                new String[]{"Patient ID", "Doctor", "Date", "Time", "Status"},
                "data/appointments.csv"
        ));

        viewPanel.add(createViewButton(
                "View Clinicians",
                "Clinicians",
                new String[]{"ID", "Name", "Speciality", "Workplace"},
                "data/clinicians.csv"
        ));

        viewPanel.add(createViewButton(
                "View Facilities",
                "Facilities",
                new String[]{"ID", "Name", "Service", "Capacity"},
                "data/facilities.csv"
        ));

        viewPanel.add(createViewButton(
                "View Prescriptions",
                "Prescriptions",
                new String[]{"ID", "Patient ID", "Medicine", "Dosage", "Status"},
                "data/prescriptions.csv"
        ));

        viewPanel.add(createViewButton(
                "View Referrals",
                "Referrals",
                new String[]{"ID", "Patient ID", "From", "To", "Urgency"},
                "data/referrals.csv"
        ));

        viewPanel.add(createViewButton(
                "View Staff",
                "Staff",
                new String[]{"ID", "Name", "Role"},
                "data/staff.csv"
        ));

        centerPanel.add(addPanel);
        centerPanel.add(viewPanel);

        mainPanel.add(centerPanel, BorderLayout.CENTER);
        add(mainPanel);
    }

    // VIEW BUTTON HELPER
    private JButton createViewButton(
            String text,
            String title,
            String[] columns,
            String path
    ) {
        JButton btn = new JButton(text);
        btn.addActionListener(e ->
                new TableView(
                        title,
                        columns,
                        util.CSVReader.read(path)
                ).setVisible(true)
        );
        return btn;
    }

    // ADD PATIENT
    private void addPatient(ActionEvent evt) {

        JTextField id = new JTextField();
        JTextField name = new JTextField();
        JTextField age = new JTextField();
        JTextField gender = new JTextField();
        JTextField contact = new JTextField();

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.add(new JLabel("Patient ID:")); panel.add(id);
        panel.add(new JLabel("Name:")); panel.add(name);
        panel.add(new JLabel("Age:")); panel.add(age);
        panel.add(new JLabel("Gender:")); panel.add(gender);
        panel.add(new JLabel("Contact:")); panel.add(contact);

        int result = JOptionPane.showConfirmDialog(
                this, panel, "Add Patient",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {
            new PatientController().addPatient(
                    new Patient(
                            id.getText(),
                            name.getText(),
                            age.getText(),
                            gender.getText(),
                            contact.getText()
                    )
            );
            JOptionPane.showMessageDialog(this, "Patient Added Successfully");
        }
    }

    // ADD APPOINTMENT 
    private void addAppointment(ActionEvent evt) {

        JTextField pid = new JTextField();
        JTextField doctor = new JTextField();
        JTextField date = new JTextField();
        JTextField time = new JTextField();
        JTextField status = new JTextField("Scheduled");

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.add(new JLabel("Patient ID:")); panel.add(pid);
        panel.add(new JLabel("Doctor Name:")); panel.add(doctor);
        panel.add(new JLabel("Date (YYYY-MM-DD):")); panel.add(date);
        panel.add(new JLabel("Time (HH:MM):")); panel.add(time);
        panel.add(new JLabel("Status:")); panel.add(status);

        int result = JOptionPane.showConfirmDialog(
                this, panel, "Add Appointment",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {
            new AppointmentController().addAppointment(
                    new Appointment(
                            pid.getText(),
                            doctor.getText(),
                            date.getText(),
                            time.getText(),
                            status.getText()
                    )
            );
            JOptionPane.showMessageDialog(this, "Appointment Added Successfully");
        }
    }

    // ADD PRESCRIPTION
    private void addPrescription(ActionEvent evt) {
        
        JTextField id = new JTextField();
        JTextField pid = new JTextField();
        JTextField medicine = new JTextField();
        JTextField dosage = new JTextField();
        JTextField status = new JTextField("Issued");

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.add(new JLabel("Prescription ID:")); panel.add(id);
        panel.add(new JLabel("Patient ID:")); panel.add(pid);
        panel.add(new JLabel("Medicine:")); panel.add(medicine);
        panel.add(new JLabel("Dosage:")); panel.add(dosage);
        panel.add(new JLabel("Status:")); panel.add(status);

        int result = JOptionPane.showConfirmDialog(
                this, panel, "Add Prescription",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {
            new PrescriptionController().addPrescription(
                    new Prescription(
                            id.getText(),
                            pid.getText(),
                            medicine.getText(),
                            dosage.getText(),
                            status.getText()
                    )
            );
            JOptionPane.showMessageDialog(this, "Prescription Added Successfully");
        }
    }

    // MAIN 
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new MainDashboard().setVisible(true)
        );
    }
}
