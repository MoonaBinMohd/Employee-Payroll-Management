import java.util.*;

public class Main {

    static ArrayList<Employee> employees = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== Employee Payroll Management =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Salary");
            System.out.println("4. Generate Payslip");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addEmployee();
                    break;

                case 2:
                    viewEmployees();
                    break;

                case 3:
                    updateSalary();
                    break;

                case 4:
                    generatePayslip();
                    break;

                case 5:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void addEmployee() {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double basic = sc.nextDouble();

        System.out.print("Enter Bonus: ");
        double bonus = sc.nextDouble();

        System.out.print("Enter Deductions: ");
        double deductions = sc.nextDouble();

        employees.add(new Employee(id, name, basic, bonus, deductions));

        System.out.println("Employee added successfully!");
    }

    static void viewEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        for (Employee e : employees) {

            System.out.println("\nEmployee ID: " + e.id);
            System.out.println("Name: " + e.name);
            System.out.println("Basic Salary: " + e.basicSalary);
            System.out.println("Bonus: " + e.bonus);
            System.out.println("Deductions: " + e.deductions);
            System.out.println("Net Salary: " + e.calculateNetSalary());
        }
    }

    static void updateSalary() {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        for (Employee e : employees) {

            if (e.id == id) {

                System.out.print("Enter New Basic Salary: ");
                e.basicSalary = sc.nextDouble();

                System.out.print("Enter Bonus: ");
                e.bonus = sc.nextDouble();

                System.out.print("Enter Deductions: ");
                e.deductions = sc.nextDouble();

                System.out.println("Salary updated successfully!");
                return;
            }
        }

        System.out.println("Employee not found.");
    }

    static void generatePayslip() {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        for (Employee e : employees) {

            if (e.id == id) {

                System.out.println("\n====== PAYSLIP ======");
                System.out.println("Employee ID : " + e.id);
                System.out.println("Name        : " + e.name);
                System.out.println("Basic Salary: " + e.basicSalary);
                System.out.println("Bonus       : " + e.bonus);
                System.out.println("Deductions  : " + e.deductions);
                System.out.println("----------------------");
                System.out.println("Net Salary  : " + e.calculateNetSalary());
                System.out.println("======================");

                return;
            }
        }

        System.out.println("Employee not found.");
    }
}