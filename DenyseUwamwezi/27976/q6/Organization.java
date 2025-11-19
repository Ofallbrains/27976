package q6;

public class Organization extends Entity {
    private String orgName;
    private String orgCode;
    private String rssbNumber;
    private String contactEmail;

    public Organization(int id, String orgName, String orgCode, String rssbNumber, String contactEmail) throws Exception {
        super(id);
        if (orgCode.length() < 3) throw new Exception("Org code must be ≥ 3 chars 27976");
        if (!rssbNumber.matches("\\d{8}")) throw new Exception("RSSB number must be 8 digits 27976");
        if (!contactEmail.contains("@")) throw new Exception("Invalid email 27976");

        this.orgName = orgName;
        this.orgCode = orgCode;
        this.rssbNumber = rssbNumber;
        this.contactEmail = contactEmail;
    }

    public String getOrgName() { return orgName; }
    public String getOrgCode() { return orgCode; }
    public String getRssbNumber() { return rssbNumber; }
    public String getContactEmail() { return contactEmail; }
}

