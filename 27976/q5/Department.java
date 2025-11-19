package q5;

public class Department extends Institution {
    protected String departmentName;
    protected String departmentHead;

    public Department(int id, String institutionName, String code, String address,
                      String departmentName, String departmentHead) throws Exception {
        super(id, institutionName, code, address);
        if (departmentName.isEmpty() || departmentHead.isEmpty())
            throw new Exception("Department name and head cannot be empty 27976");
        this.departmentName = departmentName;
        this.departmentHead = departmentHead;
    }
}

