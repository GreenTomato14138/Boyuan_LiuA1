import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Class representing an appointment in the health service system
 * Demonstrates composition and data validation
 */
public class Appointment {
    // Instance variables
    private String patientName;
    private String mobilePhone;
    private String timeSlot;
    private HealthProfessional healthProfessional;
    private String appointmentId;
    private String status; // Scheduled, Completed, Cancelled
    private String notes;

    // Default constructor
    public Appointment() {
        this.patientName = "Unknown";
        this.mobilePhone = "0000000000";
        this.timeSlot = "09:00";
        this.healthProfessional = null;
        this.appointmentId = generateAppointmentId();
        this.status = "Scheduled";
        this.notes = "No notes";
    }

    // Parameterized constructor
    public Appointment(String patientName, String mobilePhone, String timeSlot,
                       HealthProfessional healthProfessional, String notes) {
        setPatientName(patientName);
        setMobilePhone(mobilePhone);
        setTimeSlot(timeSlot);
        this.healthProfessional = healthProfessional;
        this.appointmentId = generateAppointmentId();
        this.status = "Scheduled";
        setNotes(notes);
    }

    // Generate unique appointment ID
    private String generateAppointmentId() {
        return "APT-" + System.currentTimeMillis() % 10000;
    }

    // Validation methods
    private boolean isValidTimeSlot(String timeSlot) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
            LocalTime.parse(timeSlot, formatter);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    private boolean isValidMobilePhone(String mobilePhone) {
        return mobilePhone != null && mobilePhone.matches("\\d{10}");
    }

    // Getter and setter methods with validation
    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        if (patientName != null && !patientName.trim().isEmpty()) {
            this.patientName = patientName.trim();
        }
    }

    public String getMobilePhone() {
        return mobilePhone;
    }

    public void setMobilePhone(String mobilePhone) {
        if (isValidMobilePhone(mobilePhone)) {
            this.mobilePhone = mobilePhone;
        } else {
            System.out.println("Error: Mobile phone must be 10 digits");
        }
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        if (isValidTimeSlot(timeSlot)) {
            this.timeSlot = timeSlot;
        } else {
            System.out.println("Error: Time slot must be in HH:mm format");
        }
    }

    public HealthProfessional getHealthProfessional() {
        return healthProfessional;
    }

    public void setHealthProfessional(HealthProfessional healthProfessional) {
        this.healthProfessional = healthProfessional;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status != null && (status.equals("Scheduled") || status.equals("Completed") || status.equals("Cancelled"))) {
            this.status = status;
        }
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes != null ? notes : "No notes";
    }

    // Method to print all instance variables
    public void printDetails() {
        System.out.println("=== Appointment Details ===");
        System.out.println("Appointment ID: " + appointmentId);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Mobile Phone: " + mobilePhone);
        System.out.println("Time Slot: " + timeSlot);
        System.out.println("Status: " + status);
        System.out.println("Notes: " + notes);
        if (healthProfessional != null) {
            System.out.println("Health Professional: " + healthProfessional.getName() +
                    " (ID: " + healthProfessional.getId() + ")");
        } else {
            System.out.println("Health Professional: Not assigned");
        }
    }

    // Method to cancel appointment
    public void cancelAppointment() {
        this.status = "Cancelled";
        System.out.println("Appointment " + appointmentId + " has been cancelled.");
    }

    // Method to complete appointment
    public void completeAppointment() {
        this.status = "Completed";
        System.out.println("Appointment " + appointmentId + " has been marked as completed.");
    }

    @Override
    public String toString() {
        return String.format("Appointment{id='%s', patient='%s', phone='%s', time='%s', status='%s'}",
                appointmentId, patientName, mobilePhone, timeSlot, status);
    }
}