package ambient_intelligence.patient_monitoring;

public class NurseReport {
    private String description;
    private SeverityType severity;
    private Vitals vitals;

    public NurseReport(String description, SeverityType severity, Vitals vitals) {
        this.description = description;
        this.severity = severity;
        this.vitals = vitals;
    }

    public NurseReport() {
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public SeverityType getSeverity() {
        return severity;
    }

    public void setSeverity(SeverityType severity) {
        this.severity = severity;
    }

    public Vitals getVitals() {
        return vitals;
    }

    public void setVitals(Vitals vitals) {
        this.vitals = vitals;
    }

    public String toString() {
        return "NurseReport{" +
                "description='" + description + '\'' +
                ", severity=" + severity +
                ", vitals=" + vitals.toString() +
                '}';
    }
}
