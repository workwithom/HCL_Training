package SMART_HOSPITAL;

public record Doctor(
        int doctorId,
        String name,
        String specialization,
        double consultationFee
) {
}