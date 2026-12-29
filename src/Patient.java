
public class Patient extends Person implements Billable {

    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0;
    }

    public Patient(String name, int age,
                   String diagnosis, double outstandingBalance) {

        super(name, age);

        this.diagnosis = isValidDiagnosis(diagnosis)
                ? diagnosis : "Not assigned";

        this.outstandingBalance = isValidMoney(outstandingBalance)
                ? outstandingBalance : 0;
    }

    private boolean isValidDiagnosis(String diagnosis) {
        return diagnosis != null && !diagnosis.isBlank();
    }

    private boolean isValidMoney(double amount) {
        return Double.isFinite(amount) && amount >= 0;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public void setDiagnosis(String diagnosis) {
        if (isValidDiagnosis(diagnosis)) {
            this.diagnosis = diagnosis;
        }
    }

    @Override
    public boolean addCharge(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            return false;
        }

        double newBalance = outstandingBalance + amount;

        if (!Double.isFinite(newBalance)) {
            return false;
        }

        outstandingBalance = newBalance;
        return true;
    }

    @Override
    public boolean payBill(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            return false;
        }

        if (amount > outstandingBalance) {
            return false;
        }

        outstandingBalance -= amount;
        return true;
    }

    public String getPatientRecordLabel() {
        return "Patient Record #" + id;
    }

    @Override
    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Patient{" +
                "id=" + getId() +
                ", name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", diagnosis='" + diagnosis + '\'' +
                ", outstandingBalance=" + outstandingBalance +
                '}';
    }
}
