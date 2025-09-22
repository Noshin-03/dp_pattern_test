package xm;

public class NeurologyRecord extends PatientRecord {

    @Override
    public void printDetails() {
        System.out.println("Record ID: " + recordId + " " + patientName);
        System.out.println("Includes MRI, Cognitive Assessment");
    }
}