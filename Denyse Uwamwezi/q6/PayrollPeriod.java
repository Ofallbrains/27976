package q6;

import java.util.Date;

public class PayrollPeriod extends Employee {
    private int month;
    private int year;
    private Date startDate;
    private Date endDate;

    public PayrollPeriod(int id, String orgName, String orgCode, String rssbNumber, String contactEmail,
                         String deptName, String deptCode, String managerName,
                         int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                         int month, int year, Date startDate, Date endDate) throws Exception {
        super(id, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName,
              employeeID, fullName, position, baseSalary, rssbRegistered);
        if (month < 1 || month > 12) throw new Exception("Invalid month 27976");
        if (year < 2000) throw new Exception("Year must be ≥ 2000 27976");
        if (startDate == null || endDate == null) throw new Exception("Dates cannot be null 27976");

        this.month = month;
        this.year = year;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public int getMonth() { return month; }
    public int getYear() { return year; }
    public Date getStartDate() { return startDate; }
    public Date getEndDate() { return endDate; }
}


