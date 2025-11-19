package q5;

public class AttendanceRecord extends ClassSession {
    protected String status; 

    public AttendanceRecord(int id, String institutionName, String code, String address,
                            String departmentName, String departmentHead,
                            String courseName, String courseCode, int credits,
                            String instructorName, String email, String phone,
                            String studentName, String studentID, int age,
                            java.util.Date sessionDate, String topic,
                            String status) throws Exception {
        super(id, institutionName, code, address, departmentName, departmentHead,
              courseName, courseCode, credits, instructorName, email, phone,
              studentName, studentID, age, sessionDate, topic);
        if (!status.equals("Present") && !status.equals("Absent"))
            throw new Exception("Status must be Present or Absent 27976");
        this.status = status;
    }
}

