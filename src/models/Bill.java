package models;

public class Bill {
    private final String billId;
    private final String studentId;
    private final String roomNumber;
    private final String billingMonth;
    private double roomFee;
    private double messCharges;
    private boolean paid;
    private String paymentDate;

    public Bill(String billId, String studentId, String roomNumber, String billingMonth, double roomFee, double messCharges, boolean paid, String paymentDate) {
        this.billId = billId;
        this.studentId = studentId;
        this.roomNumber = roomNumber;
        this.billingMonth = billingMonth;
        this.roomFee = Math.max(0, roomFee);
        this.messCharges = Math.max(0, messCharges);
        this.paid = paid;
        this.paymentDate = (paymentDate != null && !paymentDate.isBlank()) ? paymentDate : "N/A";
    }

    public Bill(String billId, String studentId, String roomNumber, String billingMonth, double roomFee, double messCharges) {
        this(billId, studentId, roomNumber, billingMonth, roomFee, messCharges, false, "N/A");
    }

    public String getBillId() {
        return billId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public String getBillingMonth() {
        return billingMonth;
    }

    public double getRoomFee() {
        return roomFee;
    }

    public double getMessCharges() {
        return messCharges;
    }

    public double getTotalAmount() {
        return roomFee + messCharges;
    }

    public boolean isPaid() {
        return paid;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public void setRoomFee(double roomFee) {
        if (roomFee >= 0) {
            this.roomFee = roomFee;
        }
    }

    public void setMessCharges(double messCharges) {
        if (messCharges >= 0) {
            this.messCharges = messCharges;
        }
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    public void setPaymentDate(String paymentDate) {
        if (paymentDate != null && !paymentDate.isBlank()) {
            this.paymentDate = paymentDate;
        }
    }

    public void markAsPaid(String paymentDate) {
        this.paid = true;
        this.paymentDate = (paymentDate != null && !paymentDate.isBlank()) ? paymentDate : "N/A";
    }

    public String toFileString() {
        return billId + "," + studentId + "," + roomNumber + "," + billingMonth + "," + roomFee + "," + messCharges + "," + paid + "," + paymentDate;
    }

    @Override
    public String toString() {
        String status = paid ? "Paid (" + paymentDate + ")" : "Unpaid";
        return billId + " | Student: " + studentId + " | Room: " + roomNumber + " | Month: " + billingMonth + " | Total: Rs. " + getTotalAmount() + " | " + status;
    }
}