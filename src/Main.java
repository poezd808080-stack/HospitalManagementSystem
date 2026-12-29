
import java.util.Scanner;

public class Main {

  static Scanner scanner = new Scanner(System.in);

  public static void main(String[] args) {

    Patient p1 = new Patient(
            "John Smith", 35, "Flu", 5000
    );

    Patient p2 = new Patient();

    p2.setName("Anna Brown");
    p2.setAge(28);
    p2.setDiagnosis("Migraine");
    p2.addCharge(3000);

    Patient p3 = new Patient(
            "David Wilson", 45, "Heart Disease", 7000
    );


    Doctor d1 = new Doctor(
            "Michael Johnson", 45,
            "Cardiologist", 500000
    );

    Doctor d2 = new Doctor();

    d2.setName("Sarah Davis");
    d2.setAge(38);
    d2.setSpecialization("Neurologist");
    d2.setSalary(450000);

    Doctor d3 = new Doctor(
            "Robert Taylor", 50,
            "Surgeon", 600000
    );



    Department dep1 = new Department(
            "Cardiology",
            new Doctor[]{d1, d3}
    );

    Department dep2 = new Department(
            "Neurology",
            new Doctor[]{d2}
    );

    Department[] departments = {dep1, dep2};



    Appointment a1 = new Appointment(
            p1, d1,
            "29.12.2026", "10:00", "Room 101"
    );

    Appointment a2 = new Appointment(
            p2, d2,
            "30.12.2026", "12:30", "Room 202"
    );

    Appointment a3 = new Appointment(
            p3, d3,
            "31.12.2026", "14:00", "Room 303"
    );

    Appointment[] appointments = {a1, a2, a3};



    Patient[] patients = {p1, p2, p3};

    Doctor[] doctors = {d1, d2, d3};

    Person[] people = {
            p1, p2, p3, d1, d2, d3
    };


    System.out.println("===== POLYMORPHISM =====");

    for (Person person : people) {
      person.displayInfo();
    }

    System.out.println("\nPatient record label:");
    System.out.println(p1.getPatientRecordLabel());

    System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");


    boolean running = true;

    while (running) {

      System.out.println("\n========== MENU ==========");
      System.out.println("1. Display all patients");
      System.out.println("2. Display all doctors");
      System.out.println("3. Display departments");
      System.out.println("4. Display appointments");
      System.out.println("5. Find person by ID");
      System.out.println("6. Add patient charge");
      System.out.println("7. Pay patient bill");
      System.out.println("8. Update doctor specialization");
      System.out.println("0. Exit");
      System.out.print("Choose option: ");

      String input = scanner.nextLine();

      switch (input) {

        case "1":

          System.out.println("\n===== PATIENTS =====");

          for (Patient patient : patients) {
            patient.displayInfo();
          }

          break;


        case "2":

          System.out.println("\n===== DOCTORS =====");

          for (Doctor doctor : doctors) {
            doctor.displayInfo();
          }

          break;


        case "3":

          for (Department department : departments) {
            department.displayInfo();
          }

          break;


        case "4":

          for (Appointment appointment : appointments) {
            appointment.displayInfo();
          }

          break;


        case "5":

          System.out.print("Enter person ID: ");

          Integer searchId = readInt();

          if (searchId == null) {
            System.out.println("Invalid ID!");
            break;
          }

          Person found = findPerson(people, searchId);

          if (found != null) {
            System.out.println("Person found:");
            found.displayInfo();
          } else {
            System.out.println("Person not found!");
          }

          break;


        case "6":

          System.out.print("Enter patient ID: ");

          Integer chargeId = readInt();

          if (chargeId == null) {
            System.out.println("Invalid ID!");
            break;
          }

          Patient chargePatient =
                  findPatient(patients, chargeId);

          if (chargePatient == null) {
            System.out.println("Patient not found!");
            break;
          }

          System.out.print("Enter charge amount: ");

          Double chargeAmount = readDouble();

          if (chargeAmount == null) {
            System.out.println("Invalid amount!");
            break;
          }

          if (chargePatient.addCharge(chargeAmount)) {
            System.out.println("Charge added successfully!");
            System.out.println("New balance: "
                    + chargePatient.getOutstandingBalance());
          } else {
            System.out.println("Charge rejected!");
          }

          break;


        case "7":

          System.out.print("Enter patient ID: ");

          Integer payId = readInt();

          if (payId == null) {
            System.out.println("Invalid ID!");
            break;
          }

          Patient payPatient = findPatient(patients, payId);

          if (payPatient == null) {
            System.out.println("Patient not found!");
            break;
          }

          System.out.print("Enter payment amount: ");

          Double payment = readDouble();

          if (payment == null) {
            System.out.println("Invalid amount!");
            break;
          }

          if (payPatient.payBill(payment)) {
            System.out.println("Payment successful!");
            System.out.println("Remaining balance: "
                    + payPatient.getOutstandingBalance());
          } else {
            System.out.println("Payment rejected!");
          }

          break;


        case "8":

          System.out.print("Enter doctor ID: ");

          Integer doctorId = readInt();

          if (doctorId == null) {
            System.out.println("Invalid ID!");
            break;
          }

          Doctor selectedDoctor =
                  findDoctor(doctors, doctorId);

          if (selectedDoctor == null) {
            System.out.println("Doctor not found!");
            break;
          }

          System.out.print("Enter new specialization: ");

          String newSpecialization = scanner.nextLine();

          if (newSpecialization.isBlank()) {
            System.out.println("Invalid specialization!");
          } else {

            selectedDoctor.setSpecialization(
                    newSpecialization
            );

            System.out.println(
                    "Specialization updated successfully!"
            );

            System.out.println(selectedDoctor);

            System.out.println(
                    "\nUpdated information in appointments:"
            );

            for (Appointment appointment : appointments) {

              if (appointment.getDoctor() == selectedDoctor) {
                appointment.displayInfo();
              }
            }
          }

          break;


        case "0":

          running = false;
          System.out.println("Exiting application. Goodbye!");

          break;


        default:

          System.out.println(
                  "Invalid menu option! Try again."
          );
      }
    }

    scanner.close();
  }



  public static Person findPerson(Person[] people, int id) {

    for (Person person : people) {

      if (person.matchesId(id)) {
        return person;
      }
    }

    return null;
  }


  public static Patient findPatient(Patient[] patients, int id) {

    for (Patient patient : patients) {

      if (patient.matchesId(id)) {
        return patient;
      }
    }

    return null;
  }


  public static Doctor findDoctor(Doctor[] doctors, int id) {

    for (Doctor doctor : doctors) {

      if (doctor.matchesId(id)) {
        return doctor;
      }
    }

    return null;
  }


  // ==============================
  // SAFE INPUT METHODS
  // ==============================

  public static Integer readInt() {

    String input = scanner.nextLine();

    try {
      return Integer.parseInt(input);
    } catch (NumberFormatException e) {
      return null;
    }
  }


  public static Double readDouble() {

    String input = scanner.nextLine();

    try {
      return Double.parseDouble(input);
    } catch (NumberFormatException e) {
      return null;
    }
  }
}
