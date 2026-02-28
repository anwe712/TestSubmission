package main;

import DAO.StudentDAO;
import DAO.StudentDAOImpl;
import exception.InvalidStudentDataException;
import model.Student;

import java.util.List;
import java.util.Scanner;

public class StudentMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Runtime polymorphism
        StudentDAO dao = new StudentDAOImpl();

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    try {
                        sc.nextLine();

                        System.out.print("Enter name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter email: ");
                        String email = sc.nextLine();

                        System.out.print("Enter age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter mobile: ");
                        String mobile = sc.nextLine();

                        validateStudent(name, email, age, mobile);

                        Student s = new Student(name, email, age, mobile);
                        dao.addStudent(s);

                    } catch (InvalidStudentDataException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 2:
                    List<Student> list = dao.getAllStudents();
                    for (Student s : list) {
                        System.out.println(s);
                    }
                    break;

                case 3:
                    try {
                        System.out.print("Enter student id: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter email: ");
                        String email = sc.nextLine();

                        System.out.print("Enter age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter mobile: ");
                        String mobile = sc.nextLine();

                        validateStudent(name, email, age, mobile);

                        Student s = new Student(id, name, email, age, mobile);
                        dao.updateStudent(s);

                    } catch (InvalidStudentDataException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 4:
                    System.out.print("Enter student id: ");
                    int did = sc.nextInt();
                    dao.deleteStudent(did);
                    break;

                case 5:
                    System.out.println("Exited");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // Validation method
    private static void validateStudent(String name, String email, int age, String mobile)
            throws InvalidStudentDataException {

        if (name == null || name.trim().isEmpty() || name.matches(".*\\d.*")) {
            throw new InvalidStudentDataException("Name must not be empty or numeric");
        }

        if (email == null || !email.contains("@")) {
            throw new InvalidStudentDataException("Email must contain @");
        }

        if (age <= 0) {
            throw new InvalidStudentDataException("Age must be positive");
        }

        if (mobile == null || !mobile.matches("\\d{10}")) {
            throw new InvalidStudentDataException("Mobile must be exactly 10 digits");
        }
    }
}