package models;

public class Allocation {
    private final String allocationId;
    private final String studentId;
    private final String roomNumber;
    private final String checkInDate;
    private String checkOutDate;
    private boolean active;

    public Allocation(String allocationId, String studentId, String roomNumber, String checkInDate, String checkOutDate, boolean active) {
        this.allocationId = allocationId;
        this.studentId = studentId;
        this.roomNumber = roomNumber;
        this.checkInDate = checkInDate;
        this.checkOutDate = (checkOutDate != null && !checkOutDate.isBlank()) ? checkOutDate : "N/A";
        this.active = active;
    }

    public Allocation(String allocationId, String studentId, String roomNumber, String checkInDate) {
        this(allocationId, studentId, roomNumber, checkInDate, "N/A", true);
    }

    public String getAllocationId() {
        return allocationId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public String getCheckInDate() {
        return checkInDate;
    }

    public String getCheckOutDate() {
        return checkOutDate;
    }

    public boolean isActive() {
        return active;
    }

    public void setCheckOutDate(String checkOutDate) {
        if (checkOutDate != null && !checkOutDate.isBlank()) {
            this.checkOutDate = checkOutDate;
        }
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void checkOut(String checkOutDate) {
        this.checkOutDate = (checkOutDate != null && !checkOutDate.isBlank()) ? checkOutDate : "N/A";
        this.active = false;
    }

    public String toFileString() {
        return allocationId + "," + studentId + "," + roomNumber + "," + checkInDate + "," + checkOutDate + "," + active;
    }

    @Override
    public String toString() {
        String status = active ? "Active" : "Checked Out (" + checkOutDate + ")";
        return allocationId + " | Student: " + studentId + " | Room: " + roomNumber + " | In: " + checkInDate + " | " + status;
    }
}