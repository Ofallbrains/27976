package q6;

public class Department extends Organization {
    private String deptName;
    private String deptCode;
    private String managerName;

    public Department(int id, String orgName, String orgCode, String rssbNumber, String contactEmail,
                      String deptName, String deptCode, String managerName) throws Exception {
        super(id, orgName, orgCode, rssbNumber, contactEmail);
        if (deptCode.length() < 3 || deptName.isEmpty() || managerName.isEmpty())
            throw new Exception("Invalid department data 27976");

        this.deptName = deptName;
        this.deptCode = deptCode;
        this.managerName = managerName;
    }

    public String getDeptName() { return deptName; }
    public String getDeptCode() { return deptCode; }
    public String getManagerName() { return managerName; }
}


