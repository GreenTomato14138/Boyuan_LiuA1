/**
 * Child class representing a Cardiologist
 * Demonstrates inheritance and specialization for a different health professional type
 */
public class Cardiologist extends HealthProfessional {
    // Additional instance variables specific to Cardiologist
    private String boardCertification;
    private String subSpecialty;
    private boolean performsSurgery;
    private String[] diagnosticProcedures;
    private int successfulProcedures;

    // Default constructor
    public Cardiologist() {
        super();
        this.boardCertification = "CARDIOLOGY-BOARD-UNKNOWN";
        this.subSpecialty = "General Cardiology";
        this.performsSurgery = false;
        this.diagnosticProcedures = new String[]{"ECG", "Echocardiogram"};
        this.successfulProcedures = 0;
    }

    // Parameterized constructor
    public Cardiologist(int id, String name, String department, String email,
                        String boardCertification, String subSpecialty,
                        boolean performsSurgery, String[] diagnosticProcedures,
                        int successfulProcedures) {
        super(id, name, department, email);
        this.boardCertification = boardCertification;
        this.subSpecialty = subSpecialty;
        this.performsSurgery = performsSurgery;
        this.diagnosticProcedures = diagnosticProcedures;
        this.successfulProcedures = successfulProcedures;
    }

    // Getter and setter methods
    public String getBoardCertification() {
        return boardCertification;
    }

    public void setBoardCertification(String boardCertification) {
        this.boardCertification = boardCertification;
    }

    public String getSubSpecialty() {
        return subSpecialty;
    }

    public void setSubSpecialty(String subSpecialty) {
        this.subSpecialty = subSpecialty;
    }

    public boolean isPerformsSurgery() {
        return performsSurgery;
    }

    public void setPerformsSurgery(boolean performsSurgery) {
        this.performsSurgery = performsSurgery;
    }

    public String[] getDiagnosticProcedures() {
        return diagnosticProcedures;
    }

    public void setDiagnosticProcedures(String[] diagnosticProcedures) {
        this.diagnosticProcedures = diagnosticProcedures;
    }

    public int getSuccessfulProcedures() {
        return successfulProcedures;
    }

    public void setSuccessfulProcedures(int successfulProcedures) {
        if (successfulProcedures >= 0) {
            this.successfulProcedures = successfulProcedures;
        }
    }

    // Override parent method to provide Cardiologist-specific implementation
    @Override
    public void printDetails() {
        System.out.println("=== Cardiologist Details ===");
        super.printDetails();
        System.out.println("Board Certification: " + boardCertification);
        System.out.println("Sub-specialty: " + subSpecialty);
        System.out.println("Performs Surgery: " + (performsSurgery ? "Yes" : "No"));
        System.out.println("Successful Procedures: " + successfulProcedures);
        System.out.print("Diagnostic Procedures: ");
        for (String procedure : diagnosticProcedures) {
            System.out.print(procedure + " ");
        }
        System.out.println("\nProfessional Type: Cardiologist");
    }

    // Override professional duty method
    @Override
    public String performDuty() {
        return "Diagnosing and treating heart conditions and cardiovascular diseases";
    }

    // Cardiologist-specific methods
    public String performEchocardiogram() {
        return "Performing echocardiogram to assess heart function";
    }

    public String interpretECG() {
        return "Interpreting electrocardiogram results";
    }

    public void incrementSuccessfulProcedures() {
        this.successfulProcedures++;
    }

    @Override
    public String toString() {
        return String.format("Cardiologist{id=%d, name='%s', subSpecialty='%s', procedures=%d}",
                getId(), getName(), subSpecialty, successfulProcedures);
    }
}