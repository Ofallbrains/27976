package q5;

public class Instructor extends Course {
    protected String instructorName;
    protected String email;
    protected String phone;

    public Instructor(int id, String institutionName, String code, String address,
                      String departmentName, String departmentHead,
                      String courseName, String courseCode, int credits,
                      String instructorName, String email, String phone) throws Exception {
        super(id, institutionName, code, address, departmentName, departmentHead, courseName, courseCode, credits);
        if (!email.contains("@")) throw new Exception("Invalid email 27976");
        if (!phone.matches("\\d{10}")) throw new Exception("Phone must be 10 digits 27976");
        this.instructorName = instructorName;
        this.email = email;
        this.phone = phone;
    }
}

