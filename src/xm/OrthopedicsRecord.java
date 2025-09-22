package xm;

public class OrthopedicsRecord extends PatientRecord {
    @Override
    public void printDetails() {
        System.out.println("Record ID: " + recordId + " " + patientName);
        System.out.println("Includes X-ray, Bone Density Test");
    }
}
