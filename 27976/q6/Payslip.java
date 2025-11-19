package q6;

import java.util.Date;

public final class Payslip extends Payroll {
    private String payslipNumber;
    private Date issueDate;

    public Payslip(int id, String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, java.util.Date startDate, java.util.Date endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus,
                   String payslipNumber) throws Exception {
        super(id, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName,
              employeeID, fullName, position, baseSalary, rssbRegistered, month, year, startDate, endDate,
              basicPay, transportAllowance, housingAllowance, payeTax, loanDeduction,
              overtimeHours, overtimeRate, bonus);

        this.payslipNumber = payslipNumber;
        this.issueDate = new Date();
    }

    public void generatePayslip() {
        System.out.println("Payslip No: " + payslipNumber + " 27976");
        System.out.println("Employee: " + getFullName() + " 27976");
        System.out.println("Position: " + getPosition() + " 27976");
        System.out.println("Gross Salary: " + getGrossSalary() + " 27976");
        System.out.println("Total Deductions: " + getTotalDeductions() + " 27976");
        System.out.println("Net Salary: " + getNetSalary() + " 27976");
        System.out.println("RSSB Contribution: " + getRssbContribution() + " 27976");
        System.out.println("Issue Date: " + issueDate + " 27976");
    }
}

