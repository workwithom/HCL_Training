package SMART_HOSPITAL;

public record Patient(
        int patientId,
        String name,
        int age,
        String gender,
        String phone
) {
}