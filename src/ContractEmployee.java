public class ContractEmployee extends Employee {

    private double dailyRate;
    private int payableDays;

    public ContractEmployee(int employeeId, String employeeName,
                            String department, double dailyRate,
                            int payableDays) {

        super(employeeId, employeeName, department);

        if (!Double.isFinite(dailyRate) || dailyRate < 0) {
            throw new IllegalArgumentException("Daily rate cannot be negative.");
        }

        if (payableDays < 0 || payableDays > 31) {
            throw new IllegalArgumentException("Payable days must be between 0 and 31.");
        }

        this.dailyRate = dailyRate;
        this.payableDays = payableDays;
    }

    @Override
    public double calculateMonthlyPay() {

        return dailyRate * payableDays;
    }

    @Override
    public void displayDetails() {

        System.out.println("\n----- CONTRACT EMPLOYEE -----");

        super.displayDetails();

        System.out.println("Daily Rate   : " + dailyRate);
        System.out.println("Payable Days : " + payableDays);

        System.out.println("Monthly Pay  : " + calculateMonthlyPay());
    }
}