import java.io.*;
import java.util.*;

public class StudentManagementApp {

    static List<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static int nextId = 1000;
    static final String FILE = "students.txt";

    public static void main(String[] args) {

        Admin admin = new Admin("SystemAdmin");
        admin.displayRole();
        loadFromFile();

        while (true) {
            admin.showAdminMenu();
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 5 -> {
                    saveToFile();
                    System.out.println("Exiting system...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // ---- Functional Methods ----

    static void addStudent() {
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Course: ");
        String course = sc.nextLine();
        System.out.print("Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        students.add(new Student(++nextId, name, course, age));
        saveToFile();
        System.out.println("Student added successfully.");
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        System.out.println("\nID    Name            Course          Age");
        System.out.println("-------------------------------------------");
        students.forEach(System.out::println);
    }

    static void updateStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {
            if (s.getId() == id) {
                System.out.print("New Name: ");
                s.setName(sc.nextLine());
                System.out.print("New Course: ");
                s.setCourse(sc.nextLine());
                System.out.print("New Age: ");
                s.setAge(sc.nextInt());
                sc.nextLine();
                saveToFile();
                System.out.println("Student updated.");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    static void deleteStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        students.removeIf(s -> s.getId() == id);
        saveToFile();
        System.out.println("Student deleted.");
    }

    // ---- File Handling ----

    static void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE))) {
            for (Student s : students) {
                bw.write(s.toFile());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("File error.");
        }
    }

    static void loadFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                Student s = new Student(
                        Integer.parseInt(d[0]), d[1], d[2], Integer.parseInt(d[3])
                );
                students.add(s);
                nextId = Math.max(nextId, s.getId());
            }
        } catch (IOException e) { }
    }
}

