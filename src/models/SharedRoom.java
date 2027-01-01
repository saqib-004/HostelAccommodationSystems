package models;

public class SharedRoom extends Room {
    private static final double ATTACHED_BATH_CHARGES = 1500.0;
    private boolean hasAttachedBath;

    public SharedRoom(String roomNumber, int capacity, double baseFee, boolean hasAttachedBath) {
        super(roomNumber, Math.max(capacity, 2), baseFee);
        this.hasAttachedBath = hasAttachedBath;
    }

    public SharedRoom(String roomNumber, int capacity, double baseFee) {
        this(roomNumber, capacity, baseFee, false);
    }

    public boolean hasAttachedBath() {
        return hasAttachedBath;
    }

    public void setHasAttachedBath(boolean hasAttachedBath) {
        this.hasAttachedBath = hasAttachedBath;
    }

    @Override
    public String getRoomType() {
        return "Shared";
    }

    @Override
    public double calculateMonthlyFee() {
        return hasAttachedBath ? getBaseFee() + ATTACHED_BATH_CHARGES : getBaseFee();
    }

    @Override
    public String toFileString() {
        return super.toFileString() + "," + hasAttachedBath;
    }

    @Override
    public String toString() {
        return super.toString() + (hasAttachedBath ? " [Attached Bath]" : " [Common Bath]");
    }
}