package services;

import models.Bill;
import models.Room;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BillingService {
    private final List<Bill> bills;

    public BillingService() {
        this.bills = FileStorage.loadBills();
    }

    public List<Bill> getAllBills() {
        return new ArrayList<>(bills);
    }

    public List<Bill> getPaidBills() {
        List<Bill> paid = new ArrayList<>();
        for (Bill bill : bills) {
            if (bill.isPaid()) {
                paid.add(bill);
            }
        }
        return paid;
    }

    public List<Bill> getUnpaidBills() {
        List<Bill> unpaid = new ArrayList<>();
        for (Bill bill : bills) {
            if (!bill.isPaid()) {
                unpaid.add(bill);
            }
        }
        return unpaid;
    }

    public List<Bill> getBillsByStudent(String studentId) {
        List<Bill> studentBills = new ArrayList<>();
        if (studentId == null || studentId.isBlank()) {
            return studentBills;
        }
        String target = studentId.trim();
        for (Bill bill : bills) {
            if (bill.getStudentId().equalsIgnoreCase(target)) {
                studentBills.add(bill);
            }
        }
        return studentBills;
    }

    public Bill findBillById(String billId) {
        if (billId == null || billId.isBlank()) {
            return null;
        }
        String target = billId.trim();
        for (Bill bill : bills) {
            if (bill.getBillId().equalsIgnoreCase(target)) {
                return bill;
            }
        }
        return null;
    }

    public boolean hasBillForStudentAndMonth(String studentId, String billingMonth) {
        if (studentId == null || studentId.isBlank() || billingMonth == null || billingMonth.isBlank()) {
            return false;
        }
        String targetStudent = studentId.trim();
        String targetMonth = billingMonth.trim();
        for (Bill bill : bills) {
            if (bill.getStudentId().equalsIgnoreCase(targetStudent)
                    && bill.getBillingMonth().equalsIgnoreCase(targetMonth)) {
                return true;
            }
        }
        return false;
    }

    public Bill generateBill(String studentId, String roomNumber, String billingMonth, double roomFee, double messCharges) {
        if (studentId == null || studentId.isBlank()
                || roomNumber == null || roomNumber.isBlank()
                || billingMonth == null || billingMonth.isBlank()
                || roomFee < 0 || messCharges < 0) {
            return null;
        }
        if (hasBillForStudentAndMonth(studentId, billingMonth)) {
            return null;
        }
        Bill bill = new Bill(
                generateBillId(),
                studentId.trim(),
                roomNumber.trim(),
                billingMonth.trim(),
                roomFee,
                messCharges
        );
        bills.add(bill);
        FileStorage.saveBills(bills);
        return bill;
    }

    public Bill generateBill(String studentId, Room room, String billingMonth, double messCharges) {
        if (room == null) {
            return null;
        }
        return generateBill(studentId, room.getRoomNumber(), billingMonth, room.calculateMonthlyFee(), messCharges);
    }

    public boolean updateBill(String billId, double roomFee, double messCharges) {
        Bill bill = findBillById(billId);
        if (bill == null || bill.isPaid() || roomFee < 0 || messCharges < 0) {
            return false;
        }
        bill.setRoomFee(roomFee);
        bill.setMessCharges(messCharges);
        FileStorage.saveBills(bills);
        return true;
    }

    public boolean markBillAsPaid(String billId, String paymentDate) {
        Bill bill = findBillById(billId);
        if (bill == null || bill.isPaid()) {
            return false;
        }
        String date = (paymentDate != null && !paymentDate.isBlank())
                ? paymentDate.trim()
                : LocalDate.now().toString();
        bill.markAsPaid(date);
        FileStorage.saveBills(bills);
        return true;
    }

    public boolean deleteBill(String billId) {
        Bill bill = findBillById(billId);
        if (bill == null) {
            return false;
        }
        bills.remove(bill);
        FileStorage.saveBills(bills);
        return true;
    }

    public double getTotalRevenue() {
        double total = 0.0;
        for (Bill bill : bills) {
            if (bill.isPaid()) {
                total += bill.getTotalAmount();
            }
        }
        return total;
    }

    public double getTotalPendingAmount() {
        double total = 0.0;
        for (Bill bill : bills) {
            if (!bill.isPaid()) {
                total += bill.getTotalAmount();
            }
        }
        return total;
    }

    public double getTotalBilledAmount() {
        double total = 0.0;
        for (Bill bill : bills) {
            total += bill.getTotalAmount();
        }
        return total;
    }

    public void reload() {
        bills.clear();
        bills.addAll(FileStorage.loadBills());
    }

    private String generateBillId() {
        int maxNumber = 0;
        for (Bill bill : bills) {
            String id = bill.getBillId();
            if (id != null && id.startsWith("BL-")) {
                try {
                    int num = Integer.parseInt(id.substring(3).trim());
                    if (num > maxNumber) {
                        maxNumber = num;
                    }
                } catch (NumberFormatException ignored) {
                }
            }
        }
        return String.format("BL-%03d", maxNumber + 1);
    }
}