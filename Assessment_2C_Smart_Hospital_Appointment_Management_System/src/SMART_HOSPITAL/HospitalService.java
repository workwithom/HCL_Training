package SMART_HOSPITAL;




import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.function.*;

public class HospitalService {

    // Predefined doctor records
    private final List<Doctor> doctors = List.of(
            new Doctor(101, "Dr. Amit", "Cardiologist", 800),
            new Doctor(102, "Dr. Priya", "Dermatologist", 600),
            new Doctor(103, "Dr. Rahul", "Neurologist", 1000),
            new Doctor(104, "Dr. Neha", "Dentist", 500),
            new Doctor(105, "Dr. Karan", "Orthopedic", 700)
    );

    // Predefined patient records
    private final Map<Integer, Patient> patients = Map.of(
            201, new Patient(201, "Rahul", 25, "Male", "9876543210"),
            202, new Patient(202, "Priya", 22, "Female", "9876543211"),
            203, new Patient(203, "Aman", 30, "Male", "9876543212"),
            204, new Patient(204, "Sneha", 28, "Female", "9876543213")
    );

    private final List<Appointment> appointments = new ArrayList<>();

    private int nextAppointmentId = 5001;

    // Supplier functional interface
    private final Supplier<Integer> generateId =
            () -> nextAppointmentId++;

    // Display all doctors
    public void displayDoctors() {

        Consumer<Doctor> display = System.out::println;

        doctors.forEach(display);
    }

    // Search doctor by specialization
    public List<Doctor> searchDoctor(String specialization) {

        Predicate<Doctor> condition =
                doctor -> doctor.specialization()
                        .equalsIgnoreCase(specialization.strip());

        return doctors.stream()
                .filter(condition)
                .toList();
    }

    // Filter doctors by consultation fee
    public List<Doctor> filterDoctorsByFee(double fee) {

        Predicate<Doctor> condition =
                doctor -> doctor.consultationFee() > fee;

        return doctors.stream()
                .filter(condition)
                .toList();
    }

    // Sort doctors by consultation fee
    public List<Doctor> sortDoctorsByFee() {

        return doctors.stream()
                .sorted(Comparator.comparingDouble(
                        Doctor::consultationFee))
                .toList();
    }

    // Search patient using ID
    public Optional<Patient> searchPatient(int patientId) {

        return Optional.ofNullable(patients.get(patientId));
    }

    // Search doctor using ID
    public Optional<Doctor> searchDoctorById(int doctorId) {

        return doctors.stream()
                .filter(doctor -> doctor.doctorId() == doctorId)
                .findFirst();
    }

    // Get doctor names using Function
    public List<String> getDoctorNames() {

        Function<Doctor, String> getName = Doctor::name;

        return doctors.stream()
                .map(getName)
                .toList();
    }


    // Book appointment
    public Optional<Appointment> bookAppointment(
            int patientId,
            int doctorId,
            LocalDate date,
            LocalTime time) {

        Optional<Patient> patient = searchPatient(patientId);
        Optional<Doctor> doctor = searchDoctorById(doctorId);

        if (patient.isEmpty() || doctor.isEmpty()) {
            return Optional.empty();
        }

        boolean alreadyBooked = appointments.stream()
                .anyMatch(appointment ->
                        appointment.status() == AppointmentStatus.BOOKED
                                && appointment.doctor().doctorId() == doctorId
                                && appointment.appointmentDate().equals(date)
                                && appointment.appointmentTime().equals(time)
                );

        if (alreadyBooked) {
            return Optional.empty();
        }

        Appointment appointment = new Appointment(
                generateId.get(),
                patient.get(),
                doctor.get(),
                date,
                time,
                doctor.get().consultationFee(),
                AppointmentStatus.BOOKED
        );

        appointments.add(appointment);

        return Optional.of(appointment);
    }


    public BookingResult bookAppointmentResult(
            int patientId,
            int doctorId,
            LocalDate date,
            LocalTime time) {

        Optional<Patient> patient = searchPatient(patientId);
        Optional<Doctor> doctor = searchDoctorById(doctorId);

        if (patient.isEmpty()) {
            return new BookingFailure("Invalid Patient ID.");
        }

        if (doctor.isEmpty()) {
            return new BookingFailure("Invalid Doctor ID.");
        }

        Optional<Appointment> appointment =
                bookAppointment(patientId, doctorId, date, time);

        if (appointment.isEmpty()) {
            return new BookingFailure(
                    "Doctor already has an appointment at this date and time."
            );
        }

        return new BookingSuccess(appointment.get());
    }

    // Search appointment by ID
    public Optional<Appointment> searchAppointment(int appointmentId) {

        return appointments.stream()
                .filter(a -> a.appointmentId() == appointmentId)
                .findFirst();
    }

    // Cancel appointment
    public boolean cancelAppointment(int appointmentId) {

        Optional<Appointment> result = searchAppointment(appointmentId);

        if (result.isEmpty()) {
            return false;
        }

        Appointment oldAppointment = result.get();

        if (oldAppointment.status() == AppointmentStatus.CANCELLED) {
            return false;
        }

        Appointment cancelledAppointment = new Appointment(
                oldAppointment.appointmentId(),
                oldAppointment.patient(),
                oldAppointment.doctor(),
                oldAppointment.appointmentDate(),
                oldAppointment.appointmentTime(),
                oldAppointment.fee(),
                AppointmentStatus.CANCELLED
        );

        int index = appointments.indexOf(oldAppointment);
        appointments.set(index, cancelledAppointment);

        return true;
    }

    // Display today's appointments
    public List<Appointment> getTodaysAppointments() {

        return appointments.stream()
                .filter(a -> a.appointmentDate().equals(LocalDate.now()))
                .toList();
    }

    // Display all appointments
    public List<Appointment> getAllAppointments() {

        return List.copyOf(appointments);
    }
}
