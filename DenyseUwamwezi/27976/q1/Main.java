package q1;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student ID: ");
        String studentId = sc.nextLine();

        StockReport report = new StockReport(
            1, new Date(), new Date(),
            "Main Warehouse","Kigali","0780000000",
            "Electronics","ELC01",
            "ABC Supplies","abc@gmail.com","0781111111",
            "Laptop", 1200, 50,
            30, 10,
            new Date(), 20, "ABC Supplies",
            new Date(), 5, "John",
            100, 120000,
            new Date(), "All good"
        );

        System.out.println(report.generateReport(studentId));
    }
}
