package xm;

public class generateRecordId {
    //singleton
    private static generateRecordId instance;
    private int recordIdCounter = 1000;

    private generateRecordId() {}

    public static generateRecordId getInstance() {
        if (instance == null) {
            synchronized (generateRecordId.class) {
                instance = new generateRecordId();
            }
        }
        return instance;
    }

    public  int generateRecordId() {
        return recordIdCounter++;
    }
}