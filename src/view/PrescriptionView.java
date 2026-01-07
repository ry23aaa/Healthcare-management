package view;

import controller.PrescriptionController;
import model.Prescription;

import javax.swing.*;
import java.awt.*;

public class PrescriptionView extends JFrame {

    public PrescriptionView() {

        setTitle("Prescription Management");
        setSize(400, 300);
        setLocationRelativeTo(null);

        JTextField idField = new JTextField(10);
        JTextField patientField = new JTextField(10);
        JTextField medicineField = new JTextField(10);
        JTextField dosageField = new JTextField(10);

        JButton saveBtn = new JButton("Save Prescription");

        saveBtn.addActionListener(e -> {
            Prescription p = new Prescription(
                idField.getText(),
                patientField.getText(),
                medicineField.getText(),
                dosageField.getText()
            );

            new PrescriptionController().addPrescription(p);
            JOptionPane.showMessageDialog(this, "Prescription saved");
        });

        setLayout(new GridLayout(5, 2));
        add(new JLabel("Prescription ID"));
        add(idField);
        add(new JLabel("Patient ID"));
        add(patientField);
        add(new JLabel("Medication"));
        add(medicineField);
        add(new JLabel("Dosage"));
        add(dosageField);
        add(saveBtn);
    }
}

