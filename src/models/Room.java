package models;

public abstract class Room {
    private final String roomNumber;
    private final int capacity;
    private int occupiedCount;
    private double baseFee;

    public Room(String roomNumber, int capacity, double baseFee) {
        this.roomNumber = roomNumber;
        this.capacity = capacity;
        this.occupiedCount = 0;
        this.baseFee = baseFee;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getOccupiedCount() {
        return occupiedCount;
    }

    public double getBaseFee() {
        return baseFee;
    }

    public void setOccupiedCount(int occupiedCount) {
        if (occupiedCount >= 0 && occupiedCount <= capacity) {
            this.occupiedCount = occupiedCount;
        }
    }

    public void setBaseFee(double baseFee) {
        if (baseFee >= 0) {
            this.baseFee = baseFee;
        }
    }

    public boolean isAvailable() {
        return occupiedCount < capacity;
    }

    public boolean addOccupant() {
        if (isAvailable()) {
            occupiedCount++;
            return true;
        }
        return false;
    }

    public boolean removeOccupant() {
        if (occupiedCount > 0) {
            occupiedCount--;
            return true;
        }
        return false;
    }

    public abstract String getRoomType();

    public abstract double calculateMonthlyFee();

    public String toFileString() {
        return getRoomType() + "," + roomNumber + "," + capacity + "," + occupiedCount + "," + baseFee;
    }

    @Override
    public String toString() {
        return roomNumber + " (" + getRoomType() + ") - " + occupiedCount + "/" + capacity + " - Rs. " + calculateMonthlyFee();
    }
}