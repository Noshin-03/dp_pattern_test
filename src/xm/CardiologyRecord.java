package xm;

public class CardiologyRecord extends PatientRecord {

    @Override
    public void printDetails() {
        System.out.println("Record ID: " + recordId + " " + patientName);
        System.out.println("Includes ECG, Blood Pressure, Cholesterol");
    }
}
