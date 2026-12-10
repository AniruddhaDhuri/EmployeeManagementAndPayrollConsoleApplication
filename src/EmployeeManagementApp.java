import java.util.Scanner;

public class EmployeeManagementApp {

    private static final int MAX_EMPLOYEES = 100;

    // Fixed-size array to store employee objects
    private static final Employee[] employees =
            new Employee[MAX_EMPLOYEES];

    private static int employeeCount = 0;

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        boolean running = true;

        System.out.println("========================================");
        System.out.println("     EMPLOYEE MANAGEMENT SYSTEM");
        System.out.println("========================================");

        while (running) {

            displayMenu();

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addFullTimeEmployee();
                    break;

                case 2:
                    addContractEmployee();
                    break;

                case 3:
                    viewAllEmployees();
                    break;

                case 4:
                    searchEmployee();
                    break;

                case 5:
                    calculateEmployeePay();
                    break;

                case 6:
                    displayEmployeeCount();
                    break;

                case 7:
                    running = false;
                    System.out.println("Thank you for using Employee Management System.");
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1 to 7.");
            }
        }

        scanner.close();
    }

    // Display menu
    private static void displayMenu() {

        System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM ==========");
        System.out.println("1. Add Full-Time Employee");
        System.out.println("2. Add Contract Employee");
        System.out.println("3. View All Employees");
        System.out.println("4. Search Employee by ID");
        System.out.println("5. Calculate Employee Monthly Pay");
        System.out.println("6. Display Total Employee Count");
        System.out.println("7. Exit");
    }

    // Add Full-Time Employee
    private static void addFullTimeEmployee() {

        if (employeeCount == employees.length) {
            System.out.println("Employee capacity is full.");
            return;
        }

        System.out.println("\n--- Add Full-Time Employee ---");

        int id = readInt("Enter Employee ID: ");

        if (isDuplicateId(id)) {
            System.out.println("Employee ID already exists.");
            return;
        }

        String name = readText("Enter Employee Name: ");

        String department = readText("Enter Department: ");

        double basicSalary = readDouble("Enter Basic Salary: ");

        double hraPercentage = readDouble("Enter HRA Percentage: ");

        double otherAllowance = readDouble("Enter Other Allowance: ");

        try {

            Employee employee = new FullTimeEmployee(
                    id,
                    name,
                    department,
                    basicSalary,
                    hraPercentage,
                    otherAllowance
            );

            employees[employeeCount] = employee;

            employeeCount++;

            System.out.println("Full-Time Employee added successfully.");

        } catch (IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // Add Contract Employee
    private static void addContractEmployee() {

        if (employeeCount == employees.length) {
            System.out.println("Employee capacity is full.");
            return;
        }

        System.out.println("\n--- Add Contract Employee ---");

        int id = readInt("Enter Employee ID: ");

        if (isDuplicateId(id)) {
            System.out.println("Employee ID already exists.");
            return;
        }

        String name = readText("Enter Employee Name: ");

        String department = readText("Enter Department: ");

        double dailyRate = readDouble("Enter Daily Rate: ");

        int payableDays = readInt("Enter Payable Days: ");

        try {

            Employee employee = new ContractEmployee(
                    id,
                    name,
                    department,
                    dailyRate,
                    payableDays
            );

            employees[employeeCount] = employee;

            employeeCount++;

            System.out.println("Contract Employee added successfully.");

        } catch (IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // View All Employees
    private static void viewAllEmployees() {

        if (employeeCount == 0) {

            System.out.println("No employee records available.");

            return;
        }

        System.out.println("\n========== ALL EMPLOYEES ==========");

        for (int i = 0; i < employeeCount; i++) {

            employees[i].displayDetails();
        }
    }

    // Search Employee by ID
    private static void searchEmployee() {

        int id = readInt("Enter Employee ID to search: ");

        int index = findEmployeeIndex(id);

        if (index == -1) {

            System.out.println("Employee not found.");

        } else {

            System.out.println("\nEmployee Found:");

            employees[index].displayDetails();
        }
    }

    // Calculate Employee Monthly Pay
    private static void calculateEmployeePay() {

        int id = readInt("Enter Employee ID: ");

        int index = findEmployeeIndex(id);

        if (index == -1) {

            System.out.println("Employee not found.");

            return;
        }

        Employee employee = employees[index];

        // Runtime polymorphism
        double monthlyPay = employee.calculateMonthlyPay();

        System.out.println("\nEmployee Name : " +
                employee.getEmployeeName());

        System.out.println("Monthly Pay   : " + monthlyPay);
    }

    // Display Employee Count
    private static void displayEmployeeCount() {

        System.out.println("Total Employees Added: " + employeeCount);
    }

    // Find employee index using employee ID
    private static int findEmployeeIndex(int employeeId) {

        for (int i = 0; i < employeeCount; i++) {

            if (employees[i].getEmployeeId() == employeeId) {

                return i;
            }
        }

        return -1;
    }

    // Check duplicate employee ID
    private static boolean isDuplicateId(int employeeId) {

        return findEmployeeIndex(employeeId) != -1;
    }

    // Read String input
    private static String readText(String message) {

        while (true) {

            System.out.print(message);

            String value = scanner.nextLine();

            if (value != null && !value.trim().isEmpty()) {

                return value.trim();
            }

            System.out.println("Input cannot be blank. Please try again.");
        }
    }

    // Read Integer input
    private static int readInt(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine();

            try {

                return Integer.parseInt(input.trim());

            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Please enter an integer.");
            }
        }
    }

    // Read Double input
    private static double readDouble(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine();

            try {

                double value = Double.parseDouble(input.trim());

                if (Double.isFinite(value)) {

                    return value;

                } else {

                    System.out.println("Please enter a valid number.");
                }

            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Please enter a numeric value.");
            }
        }
    }
}