package ambient_intelligence.patient_monitoring;

public class SensorData {
    double pressureLevel;
    double soundLevel;

    public SensorData() {
    }
    public SensorData(double pressureLevel, double soundLevel, double moistureLevel) {
        this.pressureLevel = pressureLevel;
        this.soundLevel = soundLevel;
    }
    public double getPressureLevel() {
        return pressureLevel;
    }
    public void setPressureLevel(double pressureLevel) {
        this.pressureLevel = pressureLevel;
    }
    public double getSoundLevel() {
        return soundLevel;
    }
    public void setSoundLevel(double soundLevel) {
        this.soundLevel = soundLevel;
    }

    public String toString() {
        return "SensorData{" +
                "Pressure Level=" + pressureLevel +
                ", Sound Level=" + soundLevel +
                '}';
    }
}
