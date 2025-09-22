package xm;

public abstract class PatientRecord implements Cloneable {
    protected int recordId;
    protected String patientName;
    protected String department;

    public abstract void printDetails();

    public void setRecordId(int id) {
        this.recordId = id;
    }

    public void setPatientName(String name) {
        this.patientName = name;
    }

    public void setDepartment(String dept) {
        this.department = dept;
    }

    @Override
    public PatientRecord clone() {
        try {
            return (PatientRecord) super.clone();
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }
}