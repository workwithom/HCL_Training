package SMART_HOSPITAL;


import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    private static final HospitalService hospital = new HospitalService();

    private static final ReportService reports = new ReportService();

    public static void main(String[] args) {

        boolean running = true;

        while (running) {

            System.out.println("""
                    
                    =====================================
                    HOSPITAL APPOINTMENT MANAGEMENT
                    =====================================
                    1. Display All Doctors
                    2. Search Doctor By Specialization
                    3. Search Patient By ID
                    4. Book Appointment
                    5. Display All Appointments
                    6. Search Appointment By ID
                    7. Cancel Appointment
                    8. Display Today's Appointments
                    9. Generate Hospital Report
                    10. Generate Async Report
                    11. Exit
                    =====================================
                    """);

            System.out.print("Enter Your Choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1 -> hospital.displayDoctors();

                case 2 -> searchDoctor();

                case 3 -> searchPatient();

                case 4 -> bookAppointment();

                case 5 -> displayAppointments();

                case 6 -> searchAppointment();

                case 7 -> cancelAppointment();

                case 8 -> displayTodayAppointments();

                case 9 -> reports.generateReport(
                        hospital.getAllAppointments()
                );

                case 10 -> generateAsyncReport();

                case 11 -> {
                    System.out.println("Thank you for using the system.");
                    running = false;
                }

                default -> System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();
    }

    // Search doctor
    private static void searchDoctor() {

        System.out.print("Enter Specialization: ");
        String specialization = sc.nextLine();

        if (specialization.isBlank()) {
            System.out.println("Specialization cannot be empty.");
            return;
        }

        hospital.searchDoctor(specialization)
                .forEach(System.out::println);
    }

    // Search patient
    private static void searchPatient() {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        hospital.searchPatient(id)
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("Patient not found.")
                );
    }

    // Book appointment
    private static void bookAppointment() {

        try {
            System.out.println("\n========== BOOK APPOINTMENT ==========");

            System.out.print("Enter Patient ID: ");
            int patientId = sc.nextInt();

            System.out.print("Enter Doctor ID: ");
            int doctorId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Date (yyyy-MM-dd): ");
            String dateInput = sc.nextLine().strip();

            System.out.print("Enter Time (HH:mm): ");
            String timeInput = sc.nextLine().strip();

            if (dateInput.isBlank() || timeInput.isBlank()) {
                System.out.println("Date and time cannot be empty.");
                return;
            }

            LocalDate date = LocalDate.parse(dateInput);
            LocalTime time = LocalTime.parse(timeInput);

            BookingResult result = hospital.bookAppointmentResult(
                    patientId, doctorId, date, time
            );

            // Pattern matching with sealed interface
            switch (result) {

                case BookingSuccess success -> {
                    Appointment a = success.appointment();

                    System.out.println("\n========== CONFIRMATION ==========");
                    System.out.println("Appointment ID : " + a.appointmentId());
                    System.out.println("Patient Name   : " + a.patient().name());
                    System.out.println("Doctor Name    : " + a.doctor().name());
                    System.out.println("Appointment    : " +
                            a.appointmentDate().format(
                                    DateTimeFormatter.ofPattern("dd-MM-yyyy")));
                    System.out.println("Time           : " + a.appointmentTime());
                    System.out.println("Consultation Fee: Rs." + a.fee());
                    System.out.println("Status         : " + a.status());

                    System.out.println("\nAppointment booked successfully!");
                }

                case BookingFailure failure ->
                        System.out.println(failure.message());
            }

        } catch (Exception e) {
            System.out.println("Invalid input. Please check date, time and IDs.");
        }
    }

    // Display all appointments
    private static void displayAppointments() {

        var appointments = hospital.getAllAppointments();

        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }

        appointments.forEach(System.out::println);
    }

    // Search appointment
    private static void searchAppointment() {

        System.out.print("Enter Appointment ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        hospital.searchAppointment(id)
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("Appointment not found.")
                );
    }

    // Cancel appointment
    private static void cancelAppointment() {

        System.out.print("Enter Appointment ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (hospital.cancelAppointment(id)) {
            System.out.println("Appointment cancelled successfully.");
        } else {
            System.out.println("Appointment not found or already cancelled.");
        }
    }

    // Today's appointments
    private static void displayTodayAppointments() {

        var appointments = hospital.getTodaysAppointments();

        if (appointments.isEmpty()) {
            System.out.println("No appointments scheduled for today.");
            return;
        }

        appointments.forEach(System.out::println);
    }

    // Async report
    private static void generateAsyncReport() {

        try {
            reports.generateAsyncReport(
                    hospital.getAllAppointments()
            );
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Report generation interrupted.");
        } catch (Exception e) {
            System.out.println("Unable to generate report.");
        }
    }
}
