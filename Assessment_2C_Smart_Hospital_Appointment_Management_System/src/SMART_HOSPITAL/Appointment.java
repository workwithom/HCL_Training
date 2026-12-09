package SMART_HOSPITAL;

import java.time.LocalDate;
import java.time.LocalTime;

public record Appointment(
        int appointmentId,
        Patient patient,
        Doctor doctor,
        LocalDate appointmentDate,
        LocalTime appointmentTime,
        double fee,
        AppointmentStatus status
) {
}

enum AppointmentStatus {
    BOOKED,
    CANCELLED
}