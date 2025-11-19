package q6;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Employee Name: ");
            String name = sc.nextLine();
            System.out.print("Position: ");
            String position = sc.nextLine();
            System.out.print("Base Salary: ");
            double baseSalary = sc.nextDouble();
            System.out.print("Overtime Hours: ");
            double overtimeHours = sc.nextDouble();
            System.out.print("Overtime Rate: ");
            double overtimeRate = sc.nextDouble();
            System.out.print("Bonus: ");
            double bonus = sc.nextDouble();
            System.out.print("PAYE Tax: ");
            double paye = sc.nextDouble();
            System.out.print("Loan Deduction: ");
            double loan = sc.nextDouble();

            Payslip payslip = new Payslip(
                    1, "RSSB", "RSSB01", "12345678", "contact@rssb.rw",
                    "Finance", "FIN01", "Mr Manager",
                    1001, name, position, baseSalary, true,
                    11, 2025, new Date(), new Date(),
                    baseSalary, 5000, 10000,
                    paye, loan,
                    overtimeHours, overtimeRate, bonus,
                    "PS-001"
            );

            payslip.generatePayslip();

        } catch (Exception e) {
            System.out.println(e.getMessage() + " 27976");
        }
    }
}

