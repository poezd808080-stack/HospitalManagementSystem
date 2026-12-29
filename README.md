
# HospitalManagementSystem

## Project Description

HospitalManagementSystem is a Java console application designed to manage hospital patients, doctors, departments, appointments and patient bills.

## OOP Concepts

- Encapsulation
- Inheritance
- Polymorphism
- Abstraction
- Interfaces
- Association
- Aggregation
- Composition
- Data Validation

## Classes

- Person
- Patient
- Doctor
- Department
- Appointment
- AppointmentDetails
- Billable
- Main

## How to Run

1. Open the project in IntelliJ IDEA.
2. Open Main.java.
3. Run the main() method.
4. Use the console menu.

## Testing

| Test Scenario | Expected Result | Actual Result |
|---|---|---|
| Create patients and doctors | Unique IDs | To be tested |
| Invalid name | Safe default | To be tested |
| Invalid age | Safe default | To be tested |
| Add charge 2000 to 5000 | Balance 7000 | To be tested |
| Pay 3000 from 7000 | Balance 4000 | To be tested |
| Excessive payment | Rejected | To be tested |
| Update doctor specialization | Appointment shows new specialization | To be tested |
| Unknown ID | Error message | To be tested |
| Invalid menu input | Menu continues | To be tested |
| Exit | Application terminates | To be tested |

## Inheritance

Person is the direct superclass of Patient and Doctor.

Object is their indirect superclass.

## Object Relationships

- Department and Doctor: Aggregation
- Appointment and Patient: Association
- Appointment and Doctor: Association
- Appointment and AppointmentDetails: Composition
