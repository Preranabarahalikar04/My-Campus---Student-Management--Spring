package com.training;

import com.training.config.AppConfig;
import com.training.model.Student;
import com.training.service.StudentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        StudentService service = context.getBean(StudentService.class);
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- My Campus - Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Search Student by Name");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();
                    service.addStudent(new Student(id, name, email, course));
                    break;
                case 2:
                    List<Student> students = service.getAllStudents();
                    if (students.isEmpty()) System.out.println("No students found.");
                    else students.forEach(System.out::println);
                    break;
                case 3:
                    System.out.print("Enter ID to update: ");
                    int uid = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter New Name: ");
                    String uname = sc.nextLine();
                    System.out.print("Enter New Email: ");
                    String uemail = sc.nextLine();
                    System.out.print("Enter New Course: ");
                    String ucourse = sc.nextLine();
                    service.updateStudent(new Student(uid, uname, uemail, ucourse));
                    break;
                case 4:
                    System.out.print("Enter ID to delete: ");
                    int did = Integer.parseInt(sc.nextLine());
                    service.deleteStudent(did);
                    break;
                case 5:
                    System.out.print("Enter name to search: ");
                    String search = sc.nextLine();
                    List<Student> result = service.searchStudents(search);
                    if (result.isEmpty()) System.out.println("No student found.");
                    else result.forEach(System.out::println);
                    break;
                case 6:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);

        sc.close();
        context.close();
    }
}