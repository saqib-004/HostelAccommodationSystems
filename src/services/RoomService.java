package services;

import models.Allocation;
import models.Room;
import models.SharedRoom;
import models.SingleRoom;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RoomService {
    private final List<Room> rooms;
    private final List<Allocation> allocations;

    public RoomService() {
        this.rooms = FileStorage.loadRooms();
        this.allocations = FileStorage.loadAllocations();
    }

    public List<Room> getAllRooms() {
        return new ArrayList<>(rooms);
    }

    public List<Room> getAvailableRooms() {
        List<Room> available = new ArrayList<>();
        for (Room room : rooms) {
            if (room.isAvailable()) {
                available.add(room);
            }
        }
        return available;
    }

    public Room findRoomByNumber(String roomNumber) {
        if (roomNumber == null || roomNumber.isBlank()) {
            return null;
        }
        String target = roomNumber.trim();
        for (Room room : rooms) {
            if (room.getRoomNumber().equalsIgnoreCase(target)) {
                return room;
            }
        }
        return null;
    }

    public boolean addRoom(Room room) {
        if (room == null || room.getRoomNumber() == null || room.getRoomNumber().isBlank() || room.getBaseFee() < 0) {
            return false;
        }
        if (findRoomByNumber(room.getRoomNumber()) != null) {
            return false;
        }
        rooms.add(room);
        FileStorage.saveRooms(rooms);
        return true;
    }

    public boolean updateRoom(String roomNumber, double newBaseFee, boolean specialFeature) {
        Room room = findRoomByNumber(roomNumber);
        if (room == null || newBaseFee < 0) {
            return false;
        }
        room.setBaseFee(newBaseFee);
        if (room instanceof SingleRoom) {
            ((SingleRoom) room).setHasAc(specialFeature);
        } else if (room instanceof SharedRoom) {
            ((SharedRoom) room).setHasAttachedBath(specialFeature);
        }
        FileStorage.saveRooms(rooms);
        return true;
    }

    public boolean deleteRoom(String roomNumber) {
        Room room = findRoomByNumber(roomNumber);
        if (room == null || room.getOccupiedCount() > 0) {
            return false;
        }
        for (Allocation allocation : allocations) {
            if (allocation.isActive() && allocation.getRoomNumber().equalsIgnoreCase(room.getRoomNumber())) {
                return false;
            }
        }
        rooms.remove(room);
        FileStorage.saveRooms(rooms);
        return true;
    }

    public int getTotalCapacity() {
        int total = 0;
        for (Room room : rooms) {
            total += room.getCapacity();
        }
        return total;
    }

    public int getTotalOccupied() {
        int total = 0;
        for (Room room : rooms) {
            total += room.getOccupiedCount();
        }
        return total;
    }

    public List<Allocation> getAllAllocations() {
        return new ArrayList<>(allocations);
    }

    public List<Allocation> getActiveAllocations() {
        List<Allocation> active = new ArrayList<>();
        for (Allocation allocation : allocations) {
            if (allocation.isActive()) {
                active.add(allocation);
            }
        }
        return active;
    }

    public Allocation findAllocationById(String allocationId) {
        if (allocationId == null || allocationId.isBlank()) {
            return null;
        }
        String target = allocationId.trim();
        for (Allocation allocation : allocations) {
            if (allocation.getAllocationId().equalsIgnoreCase(target)) {
                return allocation;
            }
        }
        return null;
    }

    public Allocation findActiveAllocationByStudent(String studentId) {
        if (studentId == null || studentId.isBlank()) {
            return null;
        }
        String target = studentId.trim();
        for (Allocation allocation : allocations) {
            if (allocation.isActive() && allocation.getStudentId().equalsIgnoreCase(target)) {
                return allocation;
            }
        }
        return null;
    }

    public boolean hasActiveAllocationForStudent(String studentId) {
        return findActiveAllocationByStudent(studentId) != null;
    }

    public Allocation allocateRoom(String studentId, String roomNumber, String checkInDate) {
        if (studentId == null || studentId.isBlank() || roomNumber == null || roomNumber.isBlank()) {
            return null;
        }
        if (hasActiveAllocationForStudent(studentId)) {
            return null;
        }
        Room room = findRoomByNumber(roomNumber);
        if (room == null || !room.isAvailable()) {
            return null;
        }
        if (!room.addOccupant()) {
            return null;
        }
        String date = (checkInDate != null && !checkInDate.isBlank())
                ? checkInDate.trim()
                : LocalDate.now().toString();
        Allocation allocation = new Allocation(generateAllocationId(), studentId.trim(), room.getRoomNumber(), date);
        allocations.add(allocation);
        FileStorage.saveRooms(rooms);
        FileStorage.saveAllocations(allocations);
        return allocation;
    }

    public boolean checkOutAllocation(String allocationId, String checkOutDate) {
        Allocation allocation = findAllocationById(allocationId);
        if (allocation == null || !allocation.isActive()) {
            return false;
        }
        Room room = findRoomByNumber(allocation.getRoomNumber());
        if (room != null) {
            room.removeOccupant();
        }
        String date = (checkOutDate != null && !checkOutDate.isBlank())
                ? checkOutDate.trim()
                : LocalDate.now().toString();
        allocation.checkOut(date);
        FileStorage.saveRooms(rooms);
        FileStorage.saveAllocations(allocations);
        return true;
    }

    public void reload() {
        rooms.clear();
        rooms.addAll(FileStorage.loadRooms());
        allocations.clear();
        allocations.addAll(FileStorage.loadAllocations());
    }

    private String generateAllocationId() {
        int maxNumber = 0;
        for (Allocation allocation : allocations) {
            String id = allocation.getAllocationId();
            if (id != null && id.startsWith("AL-")) {
                try {
                    int num = Integer.parseInt(id.substring(3).trim());
                    if (num > maxNumber) {
                        maxNumber = num;
                    }
                } catch (NumberFormatException ignored) {
                }
            }
        }
        return String.format("AL-%03d", maxNumber + 1);
    }
}