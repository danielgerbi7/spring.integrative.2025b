package ambient_intelligence.patient_monitoring;

import java.util.Date;

public class BedState {
    SensorData sensorData;
    Date timestamp;
    private patientStatus status;
    private SystemMode mode;

    public BedState() {
    }

    public BedState(SensorData sensorData) {
        this.sensorData = sensorData;
        this.timestamp = new Date();
    }

    public SensorData getSensorData() {
        return sensorData;
    }
    public void setSensorData(SensorData sensorData) {
        this.sensorData = sensorData;
    }
    public Date getTimestamp() {
        return timestamp;
    }
    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }

    public patientStatus getStatus() {
        return status;
    }
    public void setStatus(patientStatus status) {
        this.status = status;
    }
    public SystemMode getMode() {
        return mode;
    }
    public void setMode(SystemMode mode) {
        this.mode = mode;
    }
    public String toString() {
        return "BedState{" +
                "Sensor Data=" + sensorData +
                ", Times tamp=" + timestamp +
                ", Status=" + status +
                ", Mode=" + mode +
                '}';
    }


}
















