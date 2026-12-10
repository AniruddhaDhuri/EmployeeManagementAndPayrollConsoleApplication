public class FullTimeEmployee extends Employee {

    private double basicSalary;
    private double hraPercentage;
    private double otherAllowance;

    public FullTimeEmployee(int employeeId, String employeeName,
                            String department, double basicSalary,
                            double hraPercentage, double otherAllowance) {

        super(employeeId, employeeName, department);

        if (!Double.isFinite(basicSalary) || basicSalary < 0) {
            throw new IllegalArgumentException("Basic salary cannot be negative.");
        }

        if (!Double.isFinite(hraPercentage) ||
                hraPercentage < 0 || hraPercentage > 100) {
            throw new IllegalArgumentException("HRA must be between 0 and 100.");
        }

        if (!Double.isFinite(otherAllowance) || otherAllowance < 0) {
            throw new IllegalArgumentException("Allowance cannot be negative.");
        }

        this.basicSalary = basicSalary;
        this.hraPercentage = hraPercentage;
        this.otherAllowance = otherAllowance;
    }

    @Override
    public double calculateMonthlyPay() {

        double hraAmount = basicSalary * hraPercentage / 100;

        return basicSalary + hraAmount + otherAllowance;
    }

    @Override
    public void displayDetails() {

        System.out.println("\n----- FULL-TIME EMPLOYEE -----");

        super.displayDetails();

        System.out.println("Basic Salary    : " + basicSalary);
        System.out.println("HRA Percentage  : " + hraPercentage);
        System.out.println("Other Allowance : " + otherAllowance);

        System.out.println("Monthly Pay     : " + calculateMonthlyPay());
    }
}