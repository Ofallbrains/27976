package q5;

import java.util.Date;

public class LeaveRequest extends AttendanceRecord {
    protected Date requestDate;
    protected String reason;
    protected boolean approved;

    public LeaveRequest(int id, String institutionName, String code, String address,
                        String departmentName, String departmentHead,
                        String courseName, String courseCode, int credits,
                        String instructorName, String email, String phone,
                        String studentName, String studentID, int age,
                        java.util.Date sessionDate, String topic,
                        String status, Date requestDate, String reason, boolean approved) throws Exception {
        super(id, institutionName, code, address, departmentName, departmentHead,
              courseName, courseCode, credits, instructorName, email, phone,
              studentName, studentID, age, sessionDate, topic, status);
        if (reason.isEmpty()) throw new Exception("Reason cannot be empty 27976");
        this.requestDate = requestDate;
        this.reason = reason;
        this.approved = approved;
    }
}

