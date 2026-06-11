import java.io.*;
import java.util.*;

class Student implements Serializable {
    private int rollNo;
    private String name;
    private String grade;

    public Student(int rollNo, String name, String grade) {
        this.rollNo = rollNo;
        this.name = name;
        this.grade = grade;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public String getGrade() {
        return grade;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "Roll No: " + rollNo +
                ", Name: " + name +
                ", Grade: " + grade;
    }
}

public class StudentManagementSystem {

    private static ArrayList<Student> students = new ArrayList<>();
    private static final String FILE_NAME = "students.dat";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        loadStudents();

        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Edit Student");
            System.out.println("6. Save & Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent(sc);
                    break;

                case 2:
                    removeStudent(sc);
                    break;

                case 3:
                    searchStudent(sc);
                    break;

                case 4:
                    displayStudents();
                    break;

                case 5:
                    editStudent(sc);
                    break;

                case 6:
                    saveStudents();
                    System.out.println("Data saved successfully.");
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void addStudent(Scanner sc) {
        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        System.out.print("Enter Grade: ");
        String grade = sc.nextLine();

        if (grade.trim().isEmpty()) {
            System.out.println("Grade cannot be empty!");
            return;
        }

        students.add(new Student(rollNo, name, grade));
        System.out.println("Student Added Successfully.");
    }

    private static void removeStudent(Scanner sc) {
        System.out.print("Enter Roll Number to Remove: ");
        int rollNo = sc.nextInt();

        Student student = findStudent(rollNo);

        if (student != null) {
            students.remove(student);
            System.out.println("Student Removed Successfully.");
        } else {
            System.out.println("Student Not Found.");
        }
    }

    private static void searchStudent(Scanner sc) {
        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();

        Student student = findStudent(rollNo);

        if (student != null) {
            System.out.println(student);
        } else {
            System.out.println("Student Not Found.");
        }
    }

    private static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No Students Available.");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
    }

    private static void editStudent(Scanner sc) {
        System.out.print("Enter Roll Number to Edit: ");
        int rollNo = sc.nextInt();
        sc.nextLine();

        Student student = findStudent(rollNo);

        if (student != null) {
            System.out.print("Enter New Name: ");
            String name = sc.nextLine();

            System.out.print("Enter New Grade: ");
            String grade = sc.nextLine();

            student.setName(name);
            student.setGrade(grade);

            System.out.println("Student Updated Successfully.");
        } else {
            System.out.println("Student Not Found.");
        }
    }

    private static Student findStudent(int rollNo) {
        for (Student student : students) {
            if (student.getRollNo() == rollNo) {
                return student;
            }
        }
        return null;
    }

    private static void saveStudents() {
        try {
            ObjectOutputStream out =
                    new ObjectOutputStream(new FileOutputStream(FILE_NAME));
            out.writeObject(students);
            out.close();
        } catch (IOException e) {
            System.out.println("Error Saving Data.");
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadStudents() {
        try {
            ObjectInputStream in =
                    new ObjectInputStream(new FileInputStream(FILE_NAME));
            students = (ArrayList<Student>) in.readObject();
            in.close();
        } catch (Exception e) {
            students = new ArrayList<>();
        }
    }
}