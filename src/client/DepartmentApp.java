package client;

import java.util.*;
import model.Department;
import service.DepartmentService;
import exception.DepartmentNotFoundException;

public class DepartmentApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DepartmentService service = new DepartmentService();
        int choice;

        do {
            System.out.println("\n1. Add Department\n2. View Department\n3. View All Departments\n4. Update Department\n5. Delete Department\n6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Location: ");
                    String location = sc.nextLine();
                    service.addDepartment(new Department(id, name, location));
                    System.out.println("Department Added.");
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    try {
                        Department dept = service.getDepartmentById(sc.nextInt());
                        System.out.println(dept);
                    } catch (DepartmentNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    List<Department> list = service.getAllDepartments();
                    list.forEach(System.out::println);
                    break;

                case 4:
                    System.out.print("Enter ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();
                    System.out.print("Enter New Location: ");
                    String newLocation = sc.nextLine();
                    try {
                        service.updateDepartment(new Department(updateId, newName, newLocation));
                        System.out.println("Department Updated.");
                    } catch (DepartmentNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 5:
                    System.out.print("Enter ID to delete: ");
                    try {
                        service.deleteDepartment(sc.nextInt());
                        System.out.println("Department Deleted.");
                    } catch (DepartmentNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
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
}