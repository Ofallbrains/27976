package q3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter employee name: ");
            String empName = sc.nextLine();

            System.out.print("Enter salary: ");
            double salary = sc.nextDouble();

            // FULL object creation
            TaxRecord record = new TaxRecord(
                    1, "RRA", "Kigali", "info@rra.rw",
                    "Income Tax", 0.30, "ITX",
                    "123456789", "John Doe", "Kigali",
                    "ABC Ltd", "987654321", "0780000000",
                    empName, salary, "111222333",
                    "November", salary,
                    0, salary,
                    "RCPT-001"
            );

            record.printRecord();

        } catch (TaxDataException e) {
            System.out.println(e.getMessage() + " 27976");
        }
    }
}

