package services;

import models.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private final List<Student> students;

    public StudentService() {
        this.students = FileStorage.loadStudents();
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public Student findStudentById(String studentId) {
        if (studentId == null || studentId.isBlank()) {
            return null;
        }
        String target = studentId.trim();
        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(target)) {
                return student;
            }
        }
        return null;
    }

    public List<Student> searchStudents(String query) {
        if (query == null || query.isBlank()) {
            return getAllStudents();
        }
        String target = query.trim().toLowerCase();
        List<Student> matches = new ArrayList<>();
        for (Student student : students) {
            if (student.getStudentId().toLowerCase().contains(target)
                    || student.getName().toLowerCase().contains(target)
                    || student.getPhone().toLowerCase().contains(target)
                    || student.getDepartment().toLowerCase().contains(target)) {
                matches.add(student);
            }
        }
        return matches;
    }

    public boolean addStudent(Student student) {
        if (student == null
                || student.getStudentId() == null || student.getStudentId().isBlank()
                || student.getName() == null || student.getName().isBlank()
                || student.getPhone() == null || student.getPhone().isBlank()
                || student.getDepartment() == null || student.getDepartment().isBlank()) {
            return false;
        }
        if (findStudentById(student.getStudentId()) != null) {
            return false;
        }
        students.add(student);
        FileStorage.saveStudents(students);
        return true;
    }

    public boolean updateStudent(String studentId, String name, String phone, String department, String emergencyContact) {
        Student student = findStudentById(studentId);
        if (student == null) {
            return false;
        }
        if (name == null || name.isBlank()
                || phone == null || phone.isBlank()
                || department == null || department.isBlank()) {
            return false;
        }
        student.setName(name.trim());
        student.setPhone(phone.trim());
        student.setDepartment(department.trim());
        if (emergencyContact != null && !emergencyContact.isBlank()) {
            student.setEmergencyContact(emergencyContact.trim());
        } else {
            student.setEmergencyContact("N/A");
        }
        FileStorage.saveStudents(students);
        return true;
    }

    public boolean deleteStudent(String studentId) {
        Student student = findStudentById(studentId);
        if (student == null) {
            return false;
        }
        students.remove(student);
        FileStorage.saveStudents(students);
        return true;
    }

    public int getTotalStudents() {
        return students.size();
    }

    public void reload() {
        students.clear();
        students.addAll(FileStorage.loadStudents());
    }

    public String generateStudentId() {
        int maxNumber = 0;
        for (Student student : students) {
            String id = student.getStudentId();
            if (id != null && id.startsWith("ST-")) {
                try {
                    int num = Integer.parseInt(id.substring(3).trim());
                    if (num > maxNumber) {
                        maxNumber = num;
                    }
                } catch (NumberFormatException ignored) {
                }
            }
        }
        return String.format("ST-%03d", maxNumber + 1);
    }
}