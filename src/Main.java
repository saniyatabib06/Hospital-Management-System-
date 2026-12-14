
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PatientManagement pm = new PatientManagement(sc);
        DoctorManagement dm = new DoctorManagement(sc);
        AppointmentManagement am = new AppointmentManagement(sc);
        BillingManagement bm = new BillingManagement(sc);

        boolean running = true;

        while (running) {

            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Patient Management");
            System.out.println("2. Doctor Management");
            System.out.println("3. Appointment Management");
            System.out.println("4. Billing Management");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                // PATIENT MANAGEMENT
                case 1:
                    boolean patientMenu = true;

                    while (patientMenu) {

                        System.out.println("\n===== PATIENT MANAGEMENT =====");
                        System.out.println("1. Add Patient");
                        System.out.println("2. Display Patients");
                        System.out.println("3. Search Patient");
                        System.out.println("4. Update Patient");
                        System.out.println("5. Delete Patient");
                        System.out.println("6. Back to Main Menu");

                        System.out.print("Enter your choice: ");
                        int pChoice = Integer.parseInt(sc.nextLine());

                        switch (pChoice) {
                            case 1:
                                pm.addPatient();
                                break;

                            case 2:
                                pm.displayPatients();
                                break;

                            case 3:
                                pm.searchPatient();
                                break;

                            case 4:
                                pm.updatePatient();
                                break;

                            case 5:
                                pm.deletePatient();
                                break;

                            case 6:
                                patientMenu = false;
                                break;

                            default:
                                System.out.println("Invalid Choice!");
                        }
                    }
                    break;

                // DOCTOR MANAGEMENT
                case 2:
                    boolean doctorMenu = true;

                    while (doctorMenu) {

                        System.out.println("\n===== DOCTOR MANAGEMENT =====");
                        System.out.println("1. Add Doctor");
                        System.out.println("2. Display Doctors");
                        System.out.println("3. Search Doctor by Specialization");
                        System.out.println("4. Update Doctor");
                        System.out.println("5. Delete Doctor");
                        System.out.println("6. Back to Main Menu");

                        System.out.print("Enter your choice: ");
                        int dChoice = Integer.parseInt(sc.nextLine());

                        switch (dChoice) {
                            case 1:
                                dm.addDoctor();
                                break;

                            case 2:
                                dm.displayDoctors();
                                break;

                            case 3:
                                dm.searchDoctorBySpecialization();
                                break;

                            case 4:
                                dm.updateDoctor();
                                break;

                            case 5:
                                dm.deleteDoctor();
                                break;

                            case 6:
                                doctorMenu = false;
                                break;

                            default:
                                System.out.println("Invalid Choice!");
                        }
                    }
                    break;

                // APPOINTMENT MANAGEMENT
                case 3:
                    boolean appointmentMenu = true;

                    while (appointmentMenu) {

                        System.out.println("\n===== APPOINTMENT MANAGEMENT =====");
                        System.out.println("1. Book Appointment");
                        System.out.println("2. Display Appointments");
                        System.out.println("3. Update Appointment");
                        System.out.println("4. Cancel Appointment");
                        System.out.println("5. Back to Main Menu");

                        System.out.print("Enter your choice: ");
                        int aChoice = Integer.parseInt(sc.nextLine());

                        switch (aChoice) {
                            case 1:
                                am.bookAppointment();
                                break;

                            case 2:
                                am.displayAppointments();
                                break;

                            case 3:
                                am.updateAppointment();
                                break;

                            case 4:
                                am.cancelAppointment();
                                break;

                            case 5:
                                appointmentMenu = false;
                                break;

                            default:
                                System.out.println("Invalid Choice!");
                        }
                    }
                    break;

                // BILLING MANAGEMENT
                case 4:
                    boolean billingMenu = true;

                    while (billingMenu) {

                        System.out.println("\n===== BILLING MANAGEMENT =====");
                        System.out.println("1. Generate Bill");
                        System.out.println("2. Display Bills");
                        System.out.println("3. Back to Main Menu");

                        System.out.print("Enter your choice: ");
                        int bChoice = Integer.parseInt(sc.nextLine());

                        switch (bChoice) {
                            case 1:
                                bm.generateBill();
                                break;

                            case 2:
                                bm.displayBills();
                                break;

                            case 3:
                                billingMenu = false;
                                break;

                            default:
                                System.out.println("Invalid Choice!");
                        }
                    }
                    break;

                // EXIT
                case 5:
                    running = false;
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }

        sc.close();
    }
}
