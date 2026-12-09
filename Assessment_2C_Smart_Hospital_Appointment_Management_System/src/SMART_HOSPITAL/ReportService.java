package SMART_HOSPITAL;


import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

public class ReportService {

    // Total appointments
    public long getTotalAppointments(List<Appointment> appointments) {

        return appointments.size();
    }

    // Count booked appointments
    public long getBookedAppointments(List<Appointment> appointments) {

        return appointments.stream()
                .filter(a -> a.status() == AppointmentStatus.BOOKED)
                .count();
    }

    // Count cancelled appointments
    public long getCancelledAppointments(List<Appointment> appointments) {

        return appointments.stream()
                .filter(a -> a.status() == AppointmentStatus.CANCELLED)
                .count();
    }

    // Calculate total revenue
    public double getTotalRevenue(List<Appointment> appointments) {

        return appointments.stream()
                .filter(a -> a.status() == AppointmentStatus.BOOKED)
                .mapToDouble(Appointment::fee)
                .sum();
    }

    // Group appointments by doctor
    public Map<String, Long> getDoctorWiseAppointments(
            List<Appointment> appointments) {

        return appointments.stream()
                .collect(Collectors.groupingBy(
                        a -> a.doctor().name(),
                        Collectors.counting()
                ));
    }

    // Find doctor with highest appointments
    public Optional<String> getTopDoctor(List<Appointment> appointments) {

        return getDoctorWiseAppointments(appointments)
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }

    // Generate normal hospital report
    public void generateReport(List<Appointment> appointments) {

        String report = """
                
                ========== HOSPITAL REPORT ==========
                
                Total Appointments    : %d
                Booked Appointments   : %d
                Cancelled Appointments: %d
                Total Revenue         : Rs. %.2f
                
                Doctor Wise Appointments:
                %s
                Top Doctor            : %s
                
                =====================================
                """.formatted(
                getTotalAppointments(appointments),
                getBookedAppointments(appointments),
                getCancelledAppointments(appointments),
                getTotalRevenue(appointments),
                getDoctorWiseAppointments(appointments),
                getTopDoctor(appointments).orElse("No appointments")
        );

        System.out.println(report);
    }

    // Generate asynchronous report
    public void generateAsyncReport(List<Appointment> appointments)
            throws InterruptedException, ExecutionException {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            // Task 1: Calculate appointment statistics
            Callable<String> statisticsTask = () -> {

                return "Total Appointments: " + getTotalAppointments(appointments)
                        + "\nBooked Appointments: " + getBookedAppointments(appointments)
                        + "\nCancelled Appointments: " + getCancelledAppointments(appointments);
            };

            // Task 2: Calculate total revenue
            Callable<Double> revenueTask = () -> getTotalRevenue(appointments);

            Future<String> statisticsFuture =
                    executor.submit(statisticsTask);

            Future<Double> revenueFuture =
                    executor.submit(revenueTask);

            String statistics = statisticsFuture.get();
            Double revenue = revenueFuture.get();

            // CompletableFuture for report generation
            CompletableFuture<String> reportFuture =
                    CompletableFuture.supplyAsync(
                                    () -> statistics + "\nTotal Revenue: Rs. " + revenue
                            )
                            .thenApply(report ->
                                    "\n========== ASYNC HOSPITAL REPORT ==========\n"
                                            + report
                                            + "\n===========================================\n"
                            );

            reportFuture.thenAccept(System.out::println).join();

        } finally {
            executor.shutdown();
        }
    }
}
