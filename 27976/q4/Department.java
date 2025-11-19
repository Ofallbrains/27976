package q4;

public class Department extends Organization {
    private String deptName;
    private String deptCode;

    public Department(int id, String orgName, String address, String contactEmail,
                      String deptName, String deptCode) throws Exception {
        super(id, orgName, address, contactEmail);
        if (deptCode.length() < 3) throw new Exception("Department code must be ≥ 3 chars 27976");
        this.deptName = deptName;
        this.deptCode = deptCode;
    }

    public String getDeptName() { return deptName; }
    public String getDeptCode() { return deptCode; }
}
