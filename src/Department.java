
public class Department {

    private String departmentName;
    private Doctor[] doctors;

    public Department(String departmentName, Doctor[] doctors) {

        if (departmentName != null && !departmentName.isBlank()) {
            this.departmentName = departmentName;
        } else {
            this.departmentName = "Not assigned";
        }

        if (doctors != null) {
            this.doctors = doctors.clone();
        } else {
            this.doctors = new Doctor[0];
        }
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public Doctor[] getDoctors() {
        return doctors.clone();
    }

    public void displayInfo() {

        System.out.println("\nDepartment: " + departmentName);
        System.out.println("Doctors:");

        for (Doctor doctor : doctors) {
            if (doctor != null) {
                doctor.displayInfo();
            }
        }
    }
}
