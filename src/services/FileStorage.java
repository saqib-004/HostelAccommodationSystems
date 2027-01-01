package services;

import models.Allocation;
import models.Bill;
import models.Room;
import models.SharedRoom;
import models.SingleRoom;
import models.Student;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {
    private static final String DATA_DIR = "data";
    private static final String ROOMS_FILE = DATA_DIR + File.separator + "rooms.txt";
    private static final String STUDENTS_FILE = DATA_DIR + File.separator + "students.txt";
    private static final String ALLOCATIONS_FILE = DATA_DIR + File.separator + "allocations.txt";
    private static final String BILLS_FILE = DATA_DIR + File.separator + "bills.txt";

    private static void ensureDataDirectory() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    public static void saveRooms(List<Room> rooms) {
        ensureDataDirectory();
        try (FileWriter writer = new FileWriter(ROOMS_FILE)) {
            for (Room room : rooms) {
                writer.write(room.toFileString() + System.lineSeparator());
            }
        } catch (IOException e) {
            System.err.println("Error saving rooms: " + e.getMessage());
        }
    }

    public static List<Room> loadRooms() {
        List<Room> rooms = new ArrayList<>();
        File file = new File(ROOMS_FILE);
        if (!file.exists()) {
            return rooms;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",", -1);
                if (parts.length < 6) {
                    continue;
                }
                try {
                    String type = parts[0].trim();
                    String roomNumber = parts[1].trim();
                    int capacity = Integer.parseInt(parts[2].trim());
                    int occupiedCount = Integer.parseInt(parts[3].trim());
                    double baseFee = Double.parseDouble(parts[4].trim());
                    boolean feature = Boolean.parseBoolean(parts[5].trim());

                    Room room;
                    if ("Single".equalsIgnoreCase(type)) {
                        room = new SingleRoom(roomNumber, baseFee, feature);
                    } else if ("Shared".equalsIgnoreCase(type)) {
                        room = new SharedRoom(roomNumber, capacity, baseFee, feature);
                    } else {
                        continue;
                    }
                    room.setOccupiedCount(occupiedCount);
                    rooms.add(room);
                } catch (NumberFormatException ignored) {
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading rooms: " + e.getMessage());
        }
        return rooms;
    }

    public static void saveStudents(List<Student> students) {
        ensureDataDirectory();
        try (FileWriter writer = new FileWriter(STUDENTS_FILE)) {
            for (Student student : students) {
                writer.write(student.toFileString() + System.lineSeparator());
            }
        } catch (IOException e) {
            System.err.println("Error saving students: " + e.getMessage());
        }
    }

    public static List<Student> loadStudents() {
        List<Student> students = new ArrayList<>();
        File file = new File(STUDENTS_FILE);
        if (!file.exists()) {
            return students;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",", -1);
                if (parts.length < 5) {
                    continue;
                }
                students.add(new Student(
                        parts[0].trim(),
                        parts[1].trim(),
                        parts[2].trim(),
                        parts[3].trim(),
                        parts[4].trim()
                ));
            }
        } catch (IOException e) {
            System.err.println("Error loading students: " + e.getMessage());
        }
        return students;
    }

    public static void saveAllocations(List<Allocation> allocations) {
        ensureDataDirectory();
        try (FileWriter writer = new FileWriter(ALLOCATIONS_FILE)) {
            for (Allocation allocation : allocations) {
                writer.write(allocation.toFileString() + System.lineSeparator());
            }
        } catch (IOException e) {
            System.err.println("Error saving allocations: " + e.getMessage());
        }
    }

    public static List<Allocation> loadAllocations() {
        List<Allocation> allocations = new ArrayList<>();
        File file = new File(ALLOCATIONS_FILE);
        if (!file.exists()) {
            return allocations;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",", -1);
                if (parts.length < 6) {
                    continue;
                }
                allocations.add(new Allocation(
                        parts[0].trim(),
                        parts[1].trim(),
                        parts[2].trim(),
                        parts[3].trim(),
                        parts[4].trim(),
                        Boolean.parseBoolean(parts[5].trim())
                ));
            }
        } catch (IOException e) {
            System.err.println("Error loading allocations: " + e.getMessage());
        }
        return allocations;
    }

    public static void saveBills(List<Bill> bills) {
        ensureDataDirectory();
        try (FileWriter writer = new FileWriter(BILLS_FILE)) {
            for (Bill bill : bills) {
                writer.write(bill.toFileString() + System.lineSeparator());
            }
        } catch (IOException e) {
            System.err.println("Error saving bills: " + e.getMessage());
        }
    }

    public static List<Bill> loadBills() {
        List<Bill> bills = new ArrayList<>();
        File file = new File(BILLS_FILE);
        if (!file.exists()) {
            return bills;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",", -1);
                if (parts.length < 8) {
                    continue;
                }
                try {
                    bills.add(new Bill(
                            parts[0].trim(),
                            parts[1].trim(),
                            parts[2].trim(),
                            parts[3].trim(),
                            Double.parseDouble(parts[4].trim()),
                            Double.parseDouble(parts[5].trim()),
                            Boolean.parseBoolean(parts[6].trim()),
                            parts[7].trim()
                    ));
                } catch (NumberFormatException ignored) {
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading bills: " + e.getMessage());
        }
        return bills;
    }
}