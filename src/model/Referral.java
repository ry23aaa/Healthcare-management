package model;

public class Referral {

    private String referralId;
    private String patientId;
    private String fromDoctor;
    private String toSpecialist;
    private String urgency;

    public Referral(String referralId, String patientId,
                    String fromDoctor, String toSpecialist, String urgency) {
        this.referralId = referralId;
        this.patientId = patientId;
        this.fromDoctor = fromDoctor;
        this.toSpecialist = toSpecialist;
        this.urgency = urgency;
    }

    public String getReferralId() { return referralId; }
    public String getPatientId() { return patientId; }
    public String getFromDoctor() { return fromDoctor; }
    public String getToSpecialist() { return toSpecialist; }
    public String getUrgency() { return urgency; }
}
