package ambient_intelligence.patient_monitoring;

import java.util.Date;

public class AbnormalEvent {
    String diagnostic;
    Date timestamp;
    NurseReport nurseReport;

    public AbnormalEvent() {
    }

    public AbnormalEvent(String diagnostic, NurseReport nurseReport) {
        this.diagnostic = diagnostic;
        this.nurseReport = nurseReport;
        this.timestamp = new Date();
    }

    public String getDiagnostic() {
        return diagnostic;
    }

    public void setDiagnostic(String diagnostic) {
        this.diagnostic = diagnostic;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }

    public NurseReport getNurseReport() {
        return nurseReport;
    }

    public void setNurseReport(NurseReport nurseReport) {
        this.nurseReport = nurseReport;
    }
}
