package controller;

import model.Referral;
import util.CSVReader;

import java.util.ArrayList;
import java.util.List;

public class ReferralController {

    private static ReferralController instance;

    private ReferralController() {
    }

    public static ReferralController getInstance() {
        if (instance == null) {
            instance = new ReferralController();
        }
        return instance;
    }

    public List<Referral> getAllReferrals() {

        List<Referral> referrals = new ArrayList<>();

        List<String[]> rows = CSVReader.read("data/referrals.csv");

        for (String[] row : rows) {
            referrals.add(new Referral(
                    row[0],  // referralId
                    row[1],  // patientId
                    row[2],  // fromDoctor
                    row[3],  // toSpecialist
                    row[4]   // urgency
            ));
        }

        return referrals;
    }
}
