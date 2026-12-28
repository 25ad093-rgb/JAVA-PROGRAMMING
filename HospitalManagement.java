import java.util.Scanner;
// Abstraction
abstract class Person {
    String name;
    int age;
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    abstract void displayDetails();
}
// Inheritance
class Patient extends Person {
    private int patientId;
    private String disease;
    Patient(String name, int age, int patientId, String disease) {
        super(name, age);
        this.patientId = patientId;
        this.disease = disease;
    }
    // Encapsulation
    public int getPatientId() {
        return patientId;
    }
    // Polymorphism
    @Override
    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Disease: " + disease);
    }
}
// Inheritance
class Doctor extends Person {
    private String specialization;
    Doctor(String name, int age, String specialization) {
        super(name, age);
        this.specialization = specialization;
    }
    // Polymorphism
    @Override
    void displayDetails() {
        System.out.println("Doctor Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Specialization: " + specialization);
    }
}
// Hospital class
class Hospital {
    Patient patient;
    Doctor doctor;
    void addPatient(Patient patient) {
        this.patient = patient;
        System.out.println("Patient Added Successfully!");
    }
    void addDoctor(Doctor doctor) {
        this.doctor = doctor;
        System.out.println("Doctor Added Successfully!");
    }
    void displayPatient() {
        if (patient != null) {
            patient.displayDetails();
        } else {
            System.out.println("No Patient Found!");
        }
    }
    void displayDoctor() {
        if (doctor != null) {
            doctor.displayDetails();
        } else {
            System.out.println("No Doctor Found!");
        }
    }
}
// Main class
public class HospitalManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hospital hospital = new Hospital();
        int choice;
        do {
            System.out.println("\n===== HOSPITAL MANAGEMENT =====");
            System.out.println("1. Add Patient");
            System.out.println("2. Display Patient");
            System.out.println("3. Add Doctor");
            System.out.println("4. Display Doctor");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter Patient Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Patient Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Disease: ");
                    String disease = sc.nextLine();
                    Patient p = new Patient(name, age, id, disease);
                    hospital.addPatient(p);
                    break;
                case 2:
                    hospital.displayPatient();
                    break;
                case 3:
                    System.out.print("Enter Doctor Age: ");
                    int dage = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Doctor Name: ");
                    String dname = sc.nextLine();
                    System.out.print("Enter Specialization: ");
                    String specialization = sc.nextLine();
                    Doctor d = new Doctor(dname, dage, specialization);
                    hospital.addDoctor(d);
                    break;
                case 4:
                    hospital.displayDoctor();
                    break;
                case 5:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 5);
        sc.close();
    }
}

