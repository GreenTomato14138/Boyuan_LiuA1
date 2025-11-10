import java.util.ArrayList;
import java.util.Scanner;

/**
 * Main class for the Health Service Appointment System
 * Demonstrates object-oriented principles and collection usage
 * Developer: Boyuan_Liu
 * Student ID: 24832410
 */
public class AssignmentOne {
    private static ArrayList<Appointment> appointments = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Health Service Appointment System ===");
        System.out.println("Developed by: Boyuan_Liu");
        System.out.println("SCU Student ID: 24832410");
        System.out.println();

        // Part 3 - Using classes and objects
        demonstratePart3();

        // Part 5 - Collection of appointments
        demonstratePart5();

        System.out.println("=== Program Completed ===");
    }

    // Part 3 - Using classes and objects
    private static void demonstratePart3() {
        System.out.println("// Part 3 – Using classes and objects");

        // Create three General Practitioner objects
        GeneralPractitioner gp1 = new GeneralPractitioner(
                1001, "Dr. Sarah Wilson", "General Practice", "s.wilson@healthservice.com",
                "GP-AUS-12345", 8, true,
                new String[]{"Preventive Care", "Chronic Disease Management", "Pediatrics"}
        );

        GeneralPractitioner gp2 = new GeneralPractitioner(
                1002, "Dr. Michael Chen", "General Practice", "m.chen@healthservice.com",
                "GP-AUS-12346", 12, false,
                new String[]{"Sports Medicine", "Men's Health", "Travel Medicine"}
        );

        GeneralPractitioner gp3 = new GeneralPractitioner(
                1003, "Dr. Emily Davis", "General Practice", "e.davis@healthservice.com",
                "GP-AUS-12347", 5, true,
                new String[]{"Women's Health", "Mental Health", "Geriatrics"}
        );

        // Create two Cardiologist objects
        Cardiologist cardio1 = new Cardiologist(
                2001, "Dr. Robert Brown", "Cardiology", "r.brown@healthservice.com",
                "CARDIOLOGY-BOARD-001", "Interventional Cardiology", true,
                new String[]{"ECG", "Echocardiogram", "Stress Test", "Cardiac Catheterization"},
                150
        );

        Cardiologist cardio2 = new Cardiologist(
                2002, "Dr. Lisa Garcia", "Cardiology", "l.garcia@healthservice.com",
                "CARDIOLOGY-BOARD-002", "Electrophysiology", false,
                new String[]{"ECG", "Holter Monitor", "EP Study", "Pacemaker Check"},
                89
        );

        // Print details of all health professionals
        System.out.println("\n--- General Practitioners ---");
        gp1.printDetails();
        System.out.println("\n" + "=".repeat(50));
        gp2.printDetails();
        System.out.println("\n" + "=".repeat(50));
        gp3.printDetails();

        System.out.println("\n--- Cardiologists ---");
        cardio1.printDetails();
        System.out.println("\n" + "=".repeat(50));
        cardio2.printDetails();

        // Demonstrate polymorphism
        System.out.println("\n--- Professional Duties (Polymorphism Demo) ---");
        HealthProfessional[] professionals = {gp1, gp2, gp3, cardio1, cardio2};
        for (HealthProfessional professional : professionals) {
            System.out.println(professional.getName() + ": " + professional.performDuty());
        }

        System.out.println("---");
    }

    // Part 5 - Collection of appointments
    private static void demonstratePart5() {
        System.out.println("// Part 5 – Collection of appointments");

        // Create sample health professionals for appointments
        GeneralPractitioner sampleGP = new GeneralPractitioner(
                1001, "Dr. Sarah Wilson", "General Practice", "s.wilson@healthservice.com",
                "GP-AUS-12345", 8, true,
                new String[]{"Preventive Care", "Chronic Disease Management"}
        );

        Cardiologist sampleCardio = new Cardiologist(
                2001, "Dr. Robert Brown", "Cardiology", "r.brown@healthservice.com",
                "CARDIOLOGY-BOARD-001", "Interventional Cardiology", true,
                new String[]{"ECG", "Echocardiogram", "Stress Test"},
                150
        );

        // Make 2 appointments with general practitioners
        System.out.println("\nCreating appointments with General Practitioners...");
        createAppointment("John Smith", "0412345678", "09:00", sampleGP, "Annual health check-up");
        createAppointment("Emma Johnson", "0498765432", "10:30", sampleGP, "Follow-up for medication review");

        // Make 2 appointments with cardiologists
        System.out.println("\nCreating appointments with Cardiologists...");
        createAppointment("David Wilson", "0432156789", "14:00", sampleCardio, "Chest pain evaluation");
        createAppointment("Sophia Brown", "0478945612", "15:30", sampleCardio, "ECG and stress test");

        // Print existing appointments
        System.out.println("\n--- All Appointments ---");
        printExistingAppointments();

        // Cancel one appointment
        System.out.println("\n--- Cancelling an Appointment ---");
        cancelBooking("0498765432"); // Cancel Emma Johnson's appointment

        // Print updated appointments
        System.out.println("\n--- Updated Appointments ---");
        printExistingAppointments();

        System.out.println("---");
    }

    /**
     * Creates a new appointment and adds it to the ArrayList
     * Demonstrates polymorphism by accepting any HealthProfessional type
     */
    public static void createAppointment(String patientName, String mobilePhone,
                                         String timeSlot, HealthProfessional professional,
                                         String notes) {
        // Validation checks
        if (patientName == null || patientName.trim().isEmpty()) {
            System.out.println("Error: Patient name cannot be empty");
            return;
        }

        if (mobilePhone == null || !mobilePhone.matches("\\d{10}")) {
            System.out.println("Error: Mobile phone must be 10 digits");
            return;
        }

        if (timeSlot == null || !timeSlot.matches("([01]?[0-9]|2[0-3]):[0-5][0-9]")) {
            System.out.println("Error: Time slot must be in HH:mm format");
            return;
        }

        if (professional == null) {
            System.out.println("Error: Health professional must be specified");
            return;
        }

        if (!professional.isAvailable()) {
            System.out.println("Error: Health professional is not available");
            return;
        }

        // Check for time slot conflicts
        for (Appointment apt : appointments) {
            if (apt.getTimeSlot().equals(timeSlot) &&
                    apt.getHealthProfessional().getId() == professional.getId() &&
                    apt.getStatus().equals("Scheduled")) {
                System.out.println("Error: Time slot conflict for " + professional.getName());
                return;
            }
        }

        // Create and add appointment
        Appointment newAppointment = new Appointment(patientName, mobilePhone, timeSlot, professional, notes);
        appointments.add(newAppointment);
        System.out.println("Appointment created successfully: " + newAppointment.getAppointmentId());
    }

    /**
     * Displays all existing appointments in the ArrayList
     */
    public static void printExistingAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No existing appointments.");
            return;
        }

        int scheduledCount = 0;
        for (Appointment appointment : appointments) {
            if (appointment.getStatus().equals("Scheduled")) {
                scheduledCount++;
                System.out.println("\n" + "=".repeat(60));
                appointment.printDetails();
            }
        }

        if (scheduledCount == 0) {
            System.out.println("No scheduled appointments.");
        } else {
            System.out.println("\nTotal scheduled appointments: " + scheduledCount);
        }
    }

    /**
     * Cancels a booking using patient's mobile phone
     */
    public static void cancelBooking(String mobilePhone) {
        if (mobilePhone == null || !mobilePhone.matches("\\d{10}")) {
            System.out.println("Error: Invalid mobile phone number");
            return;
        }

        boolean found = false;
        for (Appointment appointment : appointments) {
            if (appointment.getMobilePhone().equals(mobilePhone) &&
                    appointment.getStatus().equals("Scheduled")) {
                appointment.cancelAppointment();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Error: No scheduled appointment found for mobile phone: " + mobilePhone);
        }
    }

    // Additional utility methods for enhanced functionality
    public static void displayAppointmentStatistics() {
        int total = appointments.size();
        int scheduled = 0;
        int completed = 0;
        int cancelled = 0;

        for (Appointment apt : appointments) {
            switch (apt.getStatus()) {
                case "Scheduled": scheduled++; break;
                case "Completed": completed++; break;
                case "Cancelled": cancelled++; break;
            }
        }

        System.out.println("\n=== Appointment Statistics ===");
        System.out.println("Total Appointments: " + total);
        System.out.println("Scheduled: " + scheduled);
        System.out.println("Completed: " + completed);
        System.out.println("Cancelled: " + cancelled);
    }

    public static void findAppointmentsByProfessional(int professionalId) {
        System.out.println("\n=== Appointments for Professional ID: " + professionalId + " ===");
        boolean found = false;

        for (Appointment apt : appointments) {
            if (apt.getHealthProfessional().getId() == professionalId) {
                apt.printDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No appointments found for this professional.");
        }
    }
}