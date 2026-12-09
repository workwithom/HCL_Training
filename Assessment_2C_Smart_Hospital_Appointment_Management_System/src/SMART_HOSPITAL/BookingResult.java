package SMART_HOSPITAL;


public sealed interface BookingResult
        permits BookingSuccess, BookingFailure {
}

record BookingSuccess(Appointment appointment)
        implements BookingResult {
}

record BookingFailure(String message)
        implements BookingResult {
}
