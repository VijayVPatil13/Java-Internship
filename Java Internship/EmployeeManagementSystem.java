import java.util.Scanner;

public class EmployeeManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        while (true) {
            System.out.println("\n=== Employee Management System ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    service.addEmployee(new Employee(id, name, dept, salary));
                    System.out.println("Employee Added.");
                    break;

                case 2:
                    System.out.println("\n--- Employee List ---");
                    for (Employee e : service.getAllEmployees()) {
                        System.out.println(e);
                    }
                    break;

                case 3:
                    System.out.print("Enter Employee ID to Update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();
                    System.out.print("Enter New Department: ");
                    String newDept = sc.nextLine();
                    System.out.print("Enter New Salary: ");
                    double newSalary = sc.nextDouble();

                    if (service.updateEmployee(uid, newName, newDept, newSalary))
                        System.out.println("Employee Updated.");
                    else
                        System.out.println("Employee Not Found.");
                    break;

                case 4:
                    System.out.print("Enter Employee ID to Delete: ");
                    int did = sc.nextInt();
                    if (service.deleteEmployee(did))
                        System.out.println("Employee Deleted.");
                    else
                        System.out.println("Employee Not Found.");
                    break;

                case 5:
                    System.out.println("Exiting...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}
 
