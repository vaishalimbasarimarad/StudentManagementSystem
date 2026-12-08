
import java.util.ArrayList;
import java.util.Scanner;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.io.IOException;


class Student {
    String usn;
    String name;
    String branch;
    int semester;
    String phone;

    Student(String usn, String name, String branch,
            int semester, String phone) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.semester = semester;
        this.phone = phone;
    }

    void display() {
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
        System.out.println("Branch: " + branch);
        System.out.println("Semester: " + semester);
        System.out.println("Phone: " + phone);
        System.out.println("------------------------");
    }
}

public class StudentManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
static void saveStudents() {
    ArrayList<String> lines = new ArrayList<>();

    for (Student s : students) {
        lines.add(s.usn + "|" + s.name + "|" +
                  s.branch + "|" + s.semester + "|" + s.phone);
    }

    try {
        Files.write(
            Paths.get("students.txt"),
            lines,
            StandardCharsets.UTF_8
        );
        System.out.println("Student data saved!");
    } catch (IOException e) {
        System.out.println("Error saving student data!");
    }
}

static void loadStudents() {
    Path file = Paths.get("students.txt");

    if (!Files.exists(file)) {
        return;
    }

    try {
        for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
            String[] data = line.split("\\|", -1);

            if (data.length == 5) {
                students.add(new Student(
                    data[0],
                    data[1],
                    data[2],
                    Integer.parseInt(data[3]),
                    data[4]
                ));
            }
        }
    } catch (IOException | NumberFormatException e) {
        System.out.println("Error loading student data!");
    }
}

    


    
static Student search(String usn) {
        for (Student s : students) {
            if (s.usn.equalsIgnoreCase(usn)) {
                return s;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        loadStudents();
System.out.println("Student records loaded successfully!");

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine();

                    if (search(usn) != null) {
                        System.out.println("USN already exists!");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine();

                    System.out.print("Enter Semester: ");
                    int semester = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    students.add(new Student(
                        usn, name, branch, semester, phone
                    ));

                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students found!");
                    } else {
                        for (Student s : students) {
                            s.display();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter USN to search: ");
                    usn = sc.nextLine();

                    Student found = search(usn);

                    if (found != null) {
                        found.display();
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter USN to update: ");
                    usn = sc.nextLine();

                    found = search(usn);

                    if (found != null) {
                        System.out.print("Enter new Name: ");
                        found.name = sc.nextLine();

                        System.out.print("Enter new Branch: ");
                        found.branch = sc.nextLine();

                        System.out.print("Enter new Semester: ");
                        found.semester = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter new Phone: ");
                        found.phone = sc.nextLine();

                        System.out.println("Student updated successfully!");
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter USN to delete: ");
                    usn = sc.nextLine();

                    found = search(usn);

                    if (found != null) {
                        students.remove(found);
                        System.out.println("Student deleted successfully!");
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 6:
                    System.out.println("Thank you for using Student Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}