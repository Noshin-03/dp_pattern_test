package xm;

public class PatientRecordBuilder {
    private PatientRecord record;

    public PatientRecordBuilder(PatientRecord prototype) {
        this.record = prototype.clone();
    }

    public PatientRecordBuilder Id(int id) {
        record.setRecordId(id);
        return this;
    }

    public PatientRecordBuilder PatientName(String name) {
        record.setPatientName(name);
        return this;
    }

    public PatientRecordBuilder Department(String dept) {
        record.setDepartment(dept);
        return this;
    }

    public PatientRecord build() {
        return record;
    }
}
