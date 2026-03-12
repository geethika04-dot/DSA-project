import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

// -----------------------------------------------------
// CO5 / CO6: Real-world application of Data Structures
// Digital Attendance Monitoring System
// -----------------------------------------------------

// -----------------------------------------------------
// CO5: Enum used to represent attendance status
// -----------------------------------------------------
enum AttendanceStatus {
    PRESENT,
    ABSENT,
    LATE
}

// -----------------------------------------------------
// CO2: Student ADT (Abstract Data Type)
// Represents student information
// -----------------------------------------------------
class Student {

    private int id;
    private String name;
    private String rollNumber;

    public Student(int id, String name, String rollNumber) {
        this.id = id;
        this.name = name;
        this.rollNumber = rollNumber;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public String toString() {
        return "[" + id + "] " + name + " (" + rollNumber + ")";
    }
}

// -----------------------------------------------------
// CO2: AttendanceRecord ADT
// Stores attendance information for each student
// -----------------------------------------------------
class AttendanceRecord {

    private int studentId;
    private LocalDate date;
    private AttendanceStatus status;

    public AttendanceRecord(int studentId, LocalDate date, AttendanceStatus status) {
        this.studentId = studentId;
        this.date = date;
        this.status = status;
    }

    public int getStudentId() {
        return studentId;
    }

    public LocalDate getDate() {
        return date;
    }

    public AttendanceStatus getStatus() {
        return status;
    }
}

class AttendanceSystemCore {

    // -----------------------------------------------------
    // CO4: Using Java Collection (ArrayList)
    // Dynamic list used to store students and attendance
    // -----------------------------------------------------
    private List<Student> students;
    private List<AttendanceRecord> records;

    public AttendanceSystemCore() {
        students = new ArrayList<>();
        records = new ArrayList<>();
    }

    // -----------------------------------------------------
    // CO4: Insert operation using ArrayList
    // -----------------------------------------------------
    public void addStudent(int id, String name, String roll) {

        // -----------------------------------------------------
        // CO1: Searching algorithm using stream filter
        // Used to check duplicate student ID
        // -----------------------------------------------------
        Optional<Student> existing = students.stream()
                .filter(s -> s.getId() == id)
                .findFirst();

        if (existing.isPresent()) {
            System.out.println("Student with id " + id + " already exists.");
            return;
        }

        students.add(new Student(id, name, roll));
        System.out.println("Student added successfully.");
    }

    // -----------------------------------------------------
    // CO4: Traversal of ArrayList
    // -----------------------------------------------------
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }

        System.out.println("---- STUDENT LIST ----");

        for (Student s : students) {
            System.out.println(s);
        }
    }

    // -----------------------------------------------------
    // CO5: Attendance marking using dynamic list
    // Demonstrates insert, delete and update operations
    // -----------------------------------------------------
    public void markAttendance(int studentId, LocalDate date, AttendanceStatus status) {

        // CO1: Search student in list
        Optional<Student> student = students.stream()
                .filter(s -> s.getId() == studentId)
                .findFirst();

        if (!student.isPresent()) {
            System.out.println("Student not found.");
            return;
        }

        AttendanceRecord toRemove = null;

        // CO4: Traversal of attendance records
        for (AttendanceRecord r : records) {

            if (r.getStudentId() == studentId && r.getDate().equals(date)) {
                toRemove = r;
                break;
            }
        }

        // Delete existing record
        if (toRemove != null) {
            records.remove(toRemove);
        }

        // Insert new attendance record
        records.add(new AttendanceRecord(studentId, date, status));

        System.out.println("Attendance marked for " + student.get().getName());
    }

    // -----------------------------------------------------
    // CO5: Performance analysis of attendance records
    // Calculates attendance percentage
    // -----------------------------------------------------
    public void showStudentAttendance(int studentId) {

        Optional<Student> student = students.stream()
                .filter(s -> s.getId() == studentId)
                .findFirst();

        if (!student.isPresent()) {
            System.out.println("Student not found.");
            return;
        }

        long total = 0;
        long present = 0;

        // CO4: Traversing ArrayList
        for (AttendanceRecord r : records) {

            if (r.getStudentId() == studentId) {

                total++;

                if (r.getStatus() == AttendanceStatus.PRESENT) {
                    present++;
                }

                System.out.println(r.getDate() + " -> " + r.getStatus());
            }
        }

        double percentage = (present * 100.0) / total;

        System.out.println("Attendance % = " + percentage);
    }

    // -----------------------------------------------------
    // CO4: Searching and filtering records by date
    // -----------------------------------------------------
    public void showAttendanceByDate(LocalDate date) {

        System.out.println("Attendance on " + date);

        for (AttendanceRecord r : records) {

            if (r.getDate().equals(date)) {

                String studentName = getStudentName(r.getStudentId());

                System.out.println(studentName + " -> " + r.getStatus());
            }
        }
    }

    // -----------------------------------------------------
    // CO1: Linear search to get student name
    // -----------------------------------------------------
    private String getStudentName(int id) {

        for (Student s : students) {

            if (s.getId() == id) {
                return s.getName();
            }
        }

        return "Unknown";
    }
}

// -----------------------------------------------------
// CO6: Main class implementing full attendance system
// -----------------------------------------------------
public class AttendanceSystem1 {

    public static void main(String[] args) {

        AttendanceSystemCore system = new AttendanceSystemCore();

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== DIGITAL ATTENDANCE MONITORING SYSTEM =====");

            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Mark Attendance");
            System.out.println("4. View Student Attendance");
            System.out.println("5. View Attendance By Date");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            choice = readInt(sc);

            switch (choice) {

                case 1:

                    System.out.print("Enter student id: ");
                    int id = readInt(sc);

                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter roll number: ");
                    String roll = sc.nextLine();

                    system.addStudent(id, name, roll);
                    break;

                case 2:
                    system.viewStudents();
                    break;

                case 3:

                    System.out.print("Enter student id: ");
                    int sid = readInt(sc);

                    System.out.print("Enter date (YYYY-MM-DD): ");
                    LocalDate date = LocalDate.parse(sc.nextLine());

                    System.out.println("1.PRESENT 2.ABSENT 3.LATE");

                    int st = readInt(sc);

                    AttendanceStatus status;

                    if (st == 1)
                        status = AttendanceStatus.PRESENT;
                    else if (st == 2)
                        status = AttendanceStatus.ABSENT;
                    else
                        status = AttendanceStatus.LATE;

                    system.markAttendance(sid, date, status);

                    break;

                case 4:

                    System.out.print("Enter student id: ");
                    system.showStudentAttendance(readInt(sc));
                    break;

                case 5:

                    System.out.print("Enter date: ");
                    system.showAttendanceByDate(LocalDate.parse(sc.nextLine()));
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 6);

        sc.close();
    }

    // -----------------------------------------------------
    // CO6: Input validation method
    // -----------------------------------------------------
    private static int readInt(Scanner sc) {

        while (true) {

            try {

                return Integer.parseInt(sc.nextLine());

            } catch (Exception e) {

                System.out.print("Enter valid number: ");
            }
        }
    }
}