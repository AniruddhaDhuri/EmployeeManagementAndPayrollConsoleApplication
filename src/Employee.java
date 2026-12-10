public abstract class Employee implements Payable {

    private int employeeId;
    private String employeeName;
    private String department;

    // Parameterized constructor
    public Employee(int employeeId, String employeeName, String department) {

        if (employeeId <= 0) {
            throw new IllegalArgumentException("Employee ID must be positive.");
        }

        if (employeeName == null || employeeName.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name cannot be blank.");
        }

        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Department cannot be blank.");
        }

        this.employeeId = employeeId;
        this.employeeName = employeeName.trim();
        this.department = department.trim();
    }

    // Getters
    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDepartment() {
        return department;
    }

    // Common employee details
    public void displayDetails() {

        System.out.println("Employee ID   : " + employeeId);
        System.out.println("Employee Name : " + employeeName);
        System.out.println("Department    : " + department);
    }
}