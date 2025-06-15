package ambient_intelligence.patient_monitoring;

public class Vitals {
    private String respiratoryRate;
    private String bloodPressure;
    private String temperature;
    private String oxygenSaturation;

    public Vitals() {
    }

    public Vitals(String respiratoryRate, String bloodPressure, String temperature, String oxygenSaturation) {
        this.respiratoryRate = respiratoryRate;
        this.bloodPressure = bloodPressure;
        this.temperature = temperature;
        this.oxygenSaturation = oxygenSaturation;
    }

    public String getRespiratoryRate() {
        return respiratoryRate;
    }

    public void setRespiratoryRate(String respiratoryRate) {
        this.respiratoryRate = respiratoryRate;
    }

    public String getBloodPressure() {
        return bloodPressure;
    }

    public void setBloodPressure(String bloodPressure) {
        this.bloodPressure = bloodPressure;
    }

    public String getTemperature() {
        return temperature;
    }

    public void setTemperature(String temperature) {
        this.temperature = temperature;
    }

    public String getOxygenSaturation() {
        return oxygenSaturation;
    }

    public void setOxygenSaturation(String oxygenSaturation) {
        this.oxygenSaturation = oxygenSaturation;
    }

    public String toString() {
        return "Vitals{" +
                "respiratoryRate='" + respiratoryRate + '\'' +
                ", bloodPressure='" + bloodPressure + '\'' +
                ", temperature='" + temperature + '\'' +
                ", oxygenSaturation='" + oxygenSaturation + '\'' +
                '}';
    }
}
