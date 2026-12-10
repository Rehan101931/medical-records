public class Contraindications {
    private String medicineName;
    private PrescriptionList contraindications;
    public Contraindications(String medicineName) {
        this.medicineName = medicineName;
        contraindications = new PrescriptionList();
    }
    public String getMedicineName() {
        return medicineName;
    }
    public PrescriptionList getContraindications() {
        return contraindications;
    }
    public void add(Prescription pr) {
        contraindications.add(pr);
    }
}
