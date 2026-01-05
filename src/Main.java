import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static ArrayList<Patient> patients = new ArrayList<>();
    private static ArrayList<Doctor> doctors = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        patients.add(new Patient(1, "Aruzhan", 25, "Flu"));
        doctors.add(new Doctor(1, "Dr. Saken", "Therapist", 12));

        boolean running = true;

        while (running) {
            System.out.println("""
                    === HOSPITAL SYSTEM ===
                    1. Add Patient
                    2. View Patients
                    3. Add Doctor
                    4. View Doctors
                    0. Exit
                    Enter choice:
                    """);

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addPatient();
                case 2 -> viewPatients();
                case 3 -> addDoctor();
                case 4 -> viewDoctors();
                case 0 -> running = false;
                default -> System.out.println("Invalid choice");
            }
        }
    }

    private static void addPatient() {
        System.out.print("ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Diagnosis: ");
        String diagnosis = scanner.nextLine();

        patients.add(new Patient(id, name, age, diagnosis));
    }

    private static void viewPatients() {
        for (Patient p : patients) {
            System.out.println(p);
        }
    }

    private static void addDoctor() {
        System.out.print("ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Specialization: ");
        String spec = scanner.nextLine();
        System.out.print("Experience (years): ");
        int exp = scanner.nextInt();
        scanner.nextLine();

        doctors.add(new Doctor(id, name, spec, exp));
    }

    private static void viewDoctors() {
        for (Doctor d : doctors) {
            System.out.println(d);
        }
    }
}
