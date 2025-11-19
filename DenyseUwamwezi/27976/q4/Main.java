package q4;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Invoice> invoices = new ArrayList<>();

        try {
            System.out.print("Enter number of invoices: ");
            int n = sc.nextInt();
            sc.nextLine(); // consume newline

            for (int i = 0; i < n; i++) {
                System.out.print("Invoice No: ");
                String invNo = sc.nextLine();
                System.out.print("Invoice Amount: ");
                double amount = sc.nextDouble();
                sc.nextLine();

                Invoice inv = new Invoice(
                        1, "MyOrg", "Kigali", "contact@myorg.com",
                        "ProcDept", "PRC01",
                        "Supplier A", "123456789", "0780000000",
                        "Product A", 1000, 10,
                        "PO001", new Date(),
                        new Date(), "DeliveryMan",
                        "Inspector1", "Passed", "Good",
                        invNo, amount
                );

                invoices.add(inv);
            }

            ProcurementReport report = new ProcurementReport(
                    1, "MyOrg", "Kigali", "contact@myorg.com",
                    "ProcDept", "PRC01",
                    "Supplier A", "123456789", "0780000000",
                    "Product A", 1000, 10,
                    "PO001", new Date(),
                    new Date(), "DeliveryMan",
                    "Inspector1", "Passed", "Good",
                    invoices
            );

            report.calculateTotal();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}


