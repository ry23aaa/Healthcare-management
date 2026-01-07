package view;

import controller.StaffController;
import model.Staff;

import javax.swing.*;
import java.util.List;

public class StaffView extends JFrame {

    public StaffView() {

        setTitle("Staff");
        setSize(300, 200);
        setLocationRelativeTo(null);

        List<Staff> staff =
                new StaffController().getAllStaff();

        JOptionPane.showMessageDialog(
                this,
                "Staff Loaded: " + staff.size(),
                "Staff Info",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
