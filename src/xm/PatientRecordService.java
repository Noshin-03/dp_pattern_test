package xm;

public class PatientRecordService {
    public void generateRecord(String department, String patientName) {
        PatientRecord Prototype = PatientRecordFactory.createRecord(department);
        int id = generateRecordId.getInstance().generateRecordId();

        PatientRecordBuilder builder = new PatientRecordBuilder(Prototype);
        PatientRecord record = builder.Id(id).PatientName(patientName).Department(department).build();

        record.printDetails();
    }

    public static void main(String[] args) {
        PatientRecordService service = new PatientRecordService();
        service.generateRecord("cardiology", "Rahim");
        System.out.println();
        service.generateRecord("neurology", "Karim");
        System.out.println();
        service.generateRecord("orthopedics", "X");
        System.out.println();
    }
}
