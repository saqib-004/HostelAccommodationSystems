package models;

public class SingleRoom extends Room {
    private static final double AC_CHARGES = 3000.0;
    private boolean hasAc;

    public SingleRoom(String roomNumber, double baseFee, boolean hasAc) {
        super(roomNumber, 1, baseFee);
        this.hasAc = hasAc;
    }

    public SingleRoom(String roomNumber, double baseFee) {
        this(roomNumber, baseFee, false);
    }

    public boolean hasAc() {
        return hasAc;
    }

    public void setHasAc(boolean hasAc) {
        this.hasAc = hasAc;
    }

    @Override
    public String getRoomType() {
        return "Single";
    }

    @Override
    public double calculateMonthlyFee() {
        return hasAc ? getBaseFee() + AC_CHARGES : getBaseFee();
    }

    @Override
    public String toFileString() {
        return super.toFileString() + "," + hasAc;
    }

    @Override
    public String toString() {
        return super.toString() + (hasAc ? " [AC]" : " [Non-AC]");
    }
}