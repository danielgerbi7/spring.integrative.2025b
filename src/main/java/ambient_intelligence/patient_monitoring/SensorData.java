package ambient_intelligence.patient_monitoring;

public class SensorData {
    double presureLevel;
    double soundLevel;
    double moistureLevel;

    public SensorData() {
    }
    public SensorData(double presureLevel, double soundLevel, double moistureLevel) {
        this.presureLevel = presureLevel;
        this.soundLevel = soundLevel;
        this.moistureLevel = moistureLevel;
    }
    public double getPresureLevel() {
        return presureLevel;
    }
    public void setPresureLevel(double presureLevel) {
        this.presureLevel = presureLevel;
    }
    public double getSoundLevel() {
        return soundLevel;
    }
    public void setSoundLevel(double soundLevel) {
        this.soundLevel = soundLevel;
    }
    public double getMoistureLevel() {
        return moistureLevel;
    }
    public void setMoistureLevel(double moistureLevel) {
        this.moistureLevel = moistureLevel;
    }
    public String toString() {
        return "SensorData{" +
                "Presure Level=" + presureLevel +
                ", Sound Level=" + soundLevel +
                ", Moisture Level=" + moistureLevel +
                '}';
    }
}
