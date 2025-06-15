package ambient_intelligence.patient_monitoring;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class BedState {
    SensorData sensorData;
    private PatientStatus status;

    public BedState() {
    }

    public BedState(SensorData sensorData) {
        this.sensorData = sensorData;
    }

    public SensorData getSensorData() {
        return sensorData;
    }
    public void setSensorData(SensorData sensorData) {
        this.sensorData = sensorData;
    }

    public PatientStatus getStatus() {
        return status;
    }
    public void setStatus(PatientStatus status) {
        this.status = status;
    }

    public String toString() {
        return "BedState{" +
                "Sensor Data=" + sensorData +
                ", Status=" + status+
                '}';
    }


}
















