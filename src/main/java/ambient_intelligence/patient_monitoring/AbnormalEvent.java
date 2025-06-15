package ambient_intelligence.patient_monitoring;

public class AbnormalEvent {
    String diagnostic;
    NurseReport nurseReport;

    public AbnormalEvent() {
    }

    public AbnormalEvent(String diagnostic, NurseReport nurseReport) {
        this.diagnostic = diagnostic;
        this.nurseReport = nurseReport;
    }

    public String getDiagnostic() {
        return diagnostic;
    }

    public void setDiagnostic(String diagnostic) {
        this.diagnostic = diagnostic;
    }

    public NurseReport getNurseReport() {
        return nurseReport;
    }

    public void setNurseReport(NurseReport nurseReport) {
        this.nurseReport = nurseReport;
    }
}
