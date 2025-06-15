package ambient_intelligence.patient_monitoring.boundaries;

import ambient_intelligence.patient_monitoring.UserType;

public class PatientUserDetails extends UserDetails{

    private int roomNumber;

    public PatientUserDetails() {
    }

    public PatientUserDetails(UserType type, String passwordHash, int roomNumber) {
        super(type, passwordHash);
        this.roomNumber = roomNumber;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }
}
