import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class PatientRecord<T1, T2> {
    private T1 patientID;
    private T2 doctorAssigned;

    void addRecord(T1 patientID, T2 doctorAssigned) {
        this.patientID = patientID;
        this.doctorAssigned = doctorAssigned;
    }

    void displayRecord() {
        System.out.println("Patient ID: " + patientID + ", Doctor: " + doctorAssigned);
    }
}

public class HospitalPatientSystem {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter alphanumeric Patient ID: ");
        String id1 = br.readLine();
        System.out.print("Enter Doctor Name: ");
        String doctor1 = br.readLine();

        System.out.print("Enter numeric Patient ID: ");
        String id2 = br.readLine();
        System.out.print("Enter Doctor Name: ");
        String doctor2 = br.readLine();

        PatientRecord<String, String> p1 = new PatientRecord<>();
        p1.addRecord(id1, doctor1);
        PatientRecord<String, String> p2 = new PatientRecord<>();
        p2.addRecord(id2, doctor2);

        System.out.println("\n--- Patient Records ---");
        p1.displayRecord();
        p2.displayRecord();
    }
}
