package models;

public class Student {
    private final String studentId;
    private String name;
    private String phone;
    private String department;
    private String emergencyContact;

    public Student(String studentId, String name, String phone, String department, String emergencyContact) {
        this.studentId = studentId;
        this.name = name;
        this.phone = phone;
        this.department = department;
        this.emergencyContact = emergencyContact;
    }

    public Student(String studentId, String name, String phone, String department) {
        this(studentId, name, phone, department, "N/A");
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getDepartment() {
        return department;
    }

    public String getEmergencyContact() {
        return emergencyContact;
    }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
    }

    public void setPhone(String phone) {
        if (phone != null && !phone.isBlank()) {
            this.phone = phone;
        }
    }

    public void setDepartment(String department) {
        if (department != null && !department.isBlank()) {
            this.department = department;
        }
    }

    public void setEmergencyContact(String emergencyContact) {
        if (emergencyContact != null && !emergencyContact.isBlank()) {
            this.emergencyContact = emergencyContact;
        }
    }

    public String toFileString() {
        return studentId + "," + name + "," + phone + "," + department + "," + emergencyContact;
    }

    @Override
    public String toString() {
        return studentId + " - " + name + " (" + department + ")";
    }
}