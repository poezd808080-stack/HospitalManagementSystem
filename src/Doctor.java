
public class Doctor extends Person {

    private String specialization;
    private double salary;

    public Doctor() {
        super();
        this.specialization = "Not assigned";
        this.salary = 0;
    }

    public Doctor(String name, int age,
                  String specialization, double salary) {

        super(name, age);

        this.specialization = isValidSpecialization(specialization)
                ? specialization : "Not assigned";

        this.salary = isValidSalary(salary) ? salary : 0;
    }

    private boolean isValidSpecialization(String specialization) {
        return specialization != null && !specialization.isBlank();
    }

    private boolean isValidSalary(double salary) {
        return Double.isFinite(salary) && salary >= 0;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getSalary() {
        return salary;
    }

    public void setSpecialization(String specialization) {
        if (isValidSpecialization(specialization)) {
            this.specialization = specialization;
        }
    }

    public void setSalary(double salary) {
        if (isValidSalary(salary)) {
            this.salary = salary;
        }
    }

    @Override
    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "id=" + getId() +
                ", name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", specialization='" + specialization + '\'' +
                ", salary=" + salary +
                '}';
    }
}
