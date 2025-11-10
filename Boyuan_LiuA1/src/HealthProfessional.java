import java.util.Random;

/**
 * Base class representing a generic health professional
 * This class demonstrates abstraction and encapsulation principles
 */
public class HealthProfessional {
    // Encapsulated instance variables
    private int id;
    private String name;
    private String department;
    private String email;
    private boolean available;

    // Default constructor
    public HealthProfessional() {
        this.id = generateRandomId();
        this.name = "Unknown";
        this.department = "General";
        this.email = "unknown@healthservice.com";
        this.available = true;
    }

    // Parameterized constructor
    public HealthProfessional(int id, String name, String department, String email) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.email = email;
        this.available = true;
    }

    // Utility method to generate random ID
    private int generateRandomId() {
        Random random = new Random();
        return 1000 + random.nextInt(9000); // Generates ID between 1000-9999
    }

    // Getter and setter methods demonstrating encapsulation
    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id > 0) {
            this.id = id;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Method to print all instance variables
    public void printDetails() {
        System.out.println("Health Professional Details:");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Email: " + email);
        System.out.println("Available: " + (available ? "Yes" : "No"));
    }

    // Professional method that can be overridden by child classes
    public String performDuty() {
        return "Providing general health consultation";
    }

    @Override
    public String toString() {
        return String.format("HealthProfessional{id=%d, name='%s', department='%s', available=%s}",
                id, name, department, available);
    }
}