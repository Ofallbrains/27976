package q4;

public class Supplier extends Department {
    private String supplierName;
    private String supplierTIN;
    private String contact;

    public Supplier(int id, String orgName, String address, String contactEmail,
                    String deptName, String deptCode,
                    String supplierName, String supplierTIN, String contact) throws Exception {
        super(id, orgName, address, contactEmail, deptName, deptCode);
        if (!supplierTIN.matches("\\d{9}")) throw new Exception("TIN must be 9 digits 27976");
        if (!contact.matches("\\d{10}")) throw new Exception("Contact must be 10 digits 27976");
        this.supplierName = supplierName;
        this.supplierTIN = supplierTIN;
        this.contact = contact;
    }

    public String getSupplierName() { return supplierName; }
    public String getSupplierTIN() { return supplierTIN; }
    public String getContact() { return contact; }
}


