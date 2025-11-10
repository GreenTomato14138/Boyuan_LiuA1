/**
 * Child class representing a General Practitioner
 * Demonstrates inheritance and specialization
 */
public class GeneralPractitioner extends HealthProfessional {
    // Additional instance variables specific to GP
    private String medicalLicense;
    private int yearsOfExperience;
    private boolean bulkBilling;
    private String[] specialInterests;

    // Default constructor
    public GeneralPractitioner() {
        super(); // Call parent default constructor
        this.medicalLicense = "GP-LICENSE-UNKNOWN";
        this.yearsOfExperience = 0;
        this.bulkBilling = true;
        this.specialInterests = new String[]{"General Medicine"};
    }

    // Parameterized constructor
    public GeneralPractitioner(int id, String name, String department, String email,
                               String medicalLicense, int yearsOfExperience,
                               boolean bulkBilling, String[] specialInterests) {
        super(id, name, department, email); // Call parent parameterized constructor
        this.medicalLicense = medicalLicense;
        this.yearsOfExperience = yearsOfExperience;
        this.bulkBilling = bulkBilling;
        this.specialInterests = specialInterests;
    }

    // Getter and setter methods
    public String getMedicalLicense() {
        return medicalLicense;
    }

    public void setMedicalLicense(String medicalLicense) {
        this.medicalLicense = medicalLicense;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        if (yearsOfExperience >= 0) {
            this.yearsOfExperience = yearsOfExperience;
        }
    }

    public boolean isBulkBilling() {
        return bulkBilling;
    }

    public void setBulkBilling(boolean bulkBilling) {
        this.bulkBilling = bulkBilling;
    }

    public String[] getSpecialInterests() {
        return specialInterests;
    }

    public void setSpecialInterests(String[] specialInterests) {
        this.specialInterests = specialInterests;
    }

    // Override parent method to provide GP-specific implementation
    @Override
    public void printDetails() {
        System.out.println("=== General Practitioner Details ===");
        super.printDetails(); // Reuse parent class method
        System.out.println("Medical License: " + medicalLicense);
        System.out.println("Years of Experience: " + yearsOfExperience);
        System.out.println("Bulk Billing: " + (bulkBilling ? "Yes" : "No"));
        System.out.print("Special Interests: ");
        for (String interest : specialInterests) {
            System.out.print(interest + " ");
        }
        System.out.println("\nProfessional Type: General Practitioner");
    }

    // Override professional duty method
    @Override
    public String performDuty() {
        return "Providing primary healthcare and general medical consultations";
    }

    // GP-specific method
    public String conductHealthCheck() {
        return "Conducting comprehensive health check-up";
    }

    @Override
    public String toString() {
        return String.format("GeneralPractitioner{id=%d, name='%s', experience=%d years, bulkBilling=%s}",
                getId(), getName(), yearsOfExperience, bulkBilling);
    }
}