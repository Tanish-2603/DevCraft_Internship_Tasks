import java.util.ArrayList;
import java.util.Scanner;

class Employee {
    private String name;
    private int id;
    private String department;

    Employee(String name, int id, String department) {
        this.name = name;
        this.id = id;
        this.department = department;
    }

    String getName() {
        return name;
    }

    int getId() {
        return id;
    }

    String getDepartment() {
        return department;
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> employees = new ArrayList<>();

        while (true) {
            System.out.println("\n--- Employee Management System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. List All Employees");
            System.out.println("3. Search by Department");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter employee name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter department: ");
                    String department = sc.nextLine();

                    employees.add(new Employee(name, id, department));
                    System.out.println("Employee added successfully.");
                    break;

                case 2:
                    if (employees.isEmpty()) {
                        System.out.println("No employees found.");
                    } else {
                        System.out.println("\n--- Employee List ---");

                        for (Employee e : employees) {
                            System.out.println("Name: " + e.getName());
                            System.out.println("ID: " + e.getId());
                            System.out.println("Department: " + e.getDepartment());
                            System.out.println("-------------------");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter department to search: ");
                    String searchDept = sc.nextLine();

                    boolean found = false;

                    for (Employee e : employees) {
                        if (e.getDepartment().equalsIgnoreCase(searchDept)) {
                            System.out.println("\nName: " + e.getName());
                            System.out.println("ID: " + e.getId());
                            System.out.println("Department: " + e.getDepartment());
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No employees found in this department.");
                    }
                    break;

                case 4:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}