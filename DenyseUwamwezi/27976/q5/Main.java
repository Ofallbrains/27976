package q5;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<AttendanceRecord> records = new ArrayList<>();

        try {
            System.out.print("Enter number of sessions: ");
            int n = sc.nextInt();
            sc.nextLine(); // consume newline

            for (int i = 0; i < n; i++) {
                System.out.print("Enter status for session " + (i+1) + " (Present/Absent): ");
                String status = sc.nextLine();

                AttendanceRecord record = new AttendanceRecord(
                        1, "MyInstitute", "INST", "Kigali",
                        "CS", "Dr. Head", "Java OOP", "CS101", 3,
                        "Mr. Instructor", "email@inst.com", "0780000000",
                        "Alice", "S123", 20, new Date(), "OOP Topic",
                        status
                );
                records.add(record);
            }

            AttendanceSummary summary = new AttendanceSummary(
                    1, "MyInstitute", "INST", "Kigali",
                    "CS", "Dr. Head", "Java OOP", "CS101", 3,
                    "Mr. Instructor", "email@inst.com", "0780000000",
                    "Alice", "S123", 20, new Date(), "OOP Topic",
                    "Present", new Date(), "None", true,
                    records
            );

            summary.generateSummary(n);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

