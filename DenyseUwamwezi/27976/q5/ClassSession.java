package q5;

import java.util.Date;

public class ClassSession extends Student {
    protected Date sessionDate;
    protected String topic;

    public ClassSession(int id, String institutionName, String code, String address,
                        String departmentName, String departmentHead,
                        String courseName, String courseCode, int credits,
                        String instructorName, String email, String phone,
                        String studentName, String studentID, int age,
                        Date sessionDate, String topic) throws Exception {
        super(id, institutionName, code, address, departmentName, departmentHead,
              courseName, courseCode, credits, instructorName, email, phone,
              studentName, studentID, age);
        if (sessionDate == null || topic.isEmpty()) throw new Exception("Session date and topic cannot be null 27976");
        this.sessionDate = sessionDate;
        this.topic = topic;
    }
}

