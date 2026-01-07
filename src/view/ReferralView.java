package view;

import controller.ReferralController;
import model.Referral;

import javax.swing.*;
import java.util.List;

public class ReferralView extends JFrame {

    public ReferralView() {

        setTitle("Referrals");
        setSize(300, 200);
        setLocationRelativeTo(null);

        List<Referral> referrals =
                ReferralController.getInstance().getAllReferrals();

        JOptionPane.showMessageDialog(
                this,
                "Referrals Loaded: " + referrals.size(),
                "Referral Info",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
