package xm;

public class PatientRecordFactory {
    public static PatientRecord createRecord(String department) {
        switch (department.toLowerCase()) {
            case "cardiology":
                return new CardiologyRecord();
            case "neurology":
                return new NeurologyRecord();
            case "orthopedics":
                return new OrthopedicsRecord();
            default:
                throw new IllegalArgumentException("Unknown department: " + department);
        }
    }
}
