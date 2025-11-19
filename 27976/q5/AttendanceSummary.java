package q5;

import java.util.List;
import java.util.Date;

public final class AttendanceSummary extends LeaveRequest {
    protected Date reportDate;
    protected int totalPresent;
    protected int totalAbsent;

    public AttendanceSummary(int id, String institutionName, String code, String address,
                             String departmentName, String departmentHead,
                             String courseName, String courseCode, int credits,
                             String instructorName, String email, String phone,
                             String studentName, String studentID, int age,
                             java.util.Date sessionDate, String topic,
                             String status, java.util.Date requestDate, String reason, boolean approved,
                             List<AttendanceRecord> records) throws Exception {
        super(id, institutionName, code, address, departmentName, departmentHead,
              courseName, courseCode, credits, instructorName, email, phone,
              studentName, studentID, age, sessionDate, topic, status,
              requestDate, reason, approved);

        reportDate = new Date();
        totalPresent = 0;
        totalAbsent = 0;

        for (AttendanceRecord r : records) {
            if (r.status.equals("Present")) totalPresent++;
            else totalAbsent++;
        }
    }

    public void generateSummary(int totalSessions) {
        double attendancePercent = (totalPresent / (double) totalSessions) * 100;
        System.out.println("Report Date: " + reportDate + " 27976");
        System.out.println("Total Present: " + totalPresent + " 27976");
        System.out.println("Total Absent: " + totalAbsent + " 27976");
        System.out.println("Attendance %: " + attendancePercent + " 27976");
    }
}

