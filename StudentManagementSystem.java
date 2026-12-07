
/*
 * Student Management System (Console, No Database Needed)
 * Uses ArrayList for storage and a text file (students.txt) to save data
 * permanently. Just run it - no MySQL, no jar files required.
 */

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private int rollNo;
    private String name;
    private String course;
    private double marks;

    Student(int rollNo, String name, String course, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    int getRollNo()      { return rollNo; }
    String getName()     { return name; }
    String getCourse()   { return course; }
    double getMarks()    { return marks; }

    void setName(String name)     { this.name = name; }
    void setCourse(String course) { this.course = course; }
    void setMarks(double marks)   { this.marks = marks; }

    @Override
    public String toString() {
        return String.format("%-8d %-20s %-15s %-6.1f", rollNo, name, course, marks);
    }

    String toFileLine() {
        return rollNo + "," + name + "," + course + "," + marks;
    }
}

public class StudentManagementSystem {

    static final String FILE_NAME = "students.txt";
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadFromFile();

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1: addStudent();    break;
                    case 2: viewStudents();  break;
                    case 3: searchStudent(); break;
                    case 4: updateStudent(); break;
                    case 5: deleteStudent(); break;
                    case 6:
                        System.out.println("Thank you!");
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter numbers only where needed.");
            }
        }
    }

    static Student findStudent(int roll) {
        for (Student s : students) {
            if (s.getRollNo() == roll) return s;
        }
        return null;
    }

    static void addStudent() {
        System.out.print("Roll No: ");
        int roll = Integer.parseInt(sc.nextLine());
        if (findStudent(roll) != null) {
            System.out.println("Roll number already exists.");
            return;
        }
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Course: ");
        String course = sc.nextLine();
        System.out.print("Marks: ");
        double marks = Double.parseDouble(sc.nextLine());

        students.add(new Student(roll, name, course, marks));
        saveToFile();
        System.out.println("Student added successfully.");
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        System.out.printf("%-8s %-20s %-15s %-6s%n", "Roll", "Name", "Course", "Marks");
        System.out.println("--------------------------------------------------");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    static void searchStudent() {
        System.out.print("Enter Roll No to search: ");
        int roll = Integer.parseInt(sc.nextLine());
        Student s = findStudent(roll);
        if (s == null) {
            System.out.println("Student not found.");
        } else {
            System.out.println("Name   : " + s.getName());
            System.out.println("Course : " + s.getCourse());
            System.out.println("Marks  : " + s.getMarks());
        }
    }

    static void updateStudent() {
        System.out.print("Enter Roll No to update: ");
        int roll = Integer.parseInt(sc.nextLine());
        Student s = findStudent(roll);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.print("New Name: ");
        s.setName(sc.nextLine());
        System.out.print("New Course: ");
        s.setCourse(sc.nextLine());
        System.out.print("New Marks: ");
        s.setMarks(Double.parseDouble(sc.nextLine()));

        saveToFile();
        System.out.println("Student updated.");
    }

    static void deleteStudent() {
        System.out.print("Enter Roll No to delete: ");
        int roll = Integer.parseInt(sc.nextLine());
        Student s = findStudent(roll);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        students.remove(s);
        saveToFile();
        System.out.println("Student deleted.");
    }

    // ---------- File handling (permanent storage) ----------

    static void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                pw.println(s.toFileLine());
            }
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    static void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length == 4) {
                    students.add(new Student(Integer.parseInt(p[0]), p[1], p[2],
                            Double.parseDouble(p[3])));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}
