package q4;

public class Inspection extends Delivery {
    private String inspectorName;
    private String status;
    private String remarks;

    public Inspection(int id, String orgName, String address, String contactEmail,
                      String deptName, String deptCode,
                      String supplierName, String supplierTIN, String contact,
                      String productName, double unitPrice, int quantity,
                      String poNumber, java.util.Date orderDate,
                      java.util.Date deliveryDate, String deliveredBy,
                      String inspectorName, String status, String remarks) throws Exception {
        super(id, orgName, address, contactEmail, deptName, deptCode,
              supplierName, supplierTIN, contact,
              productName, unitPrice, quantity, poNumber, orderDate,
              deliveryDate, deliveredBy);

        if (!status.equals("Passed") && !status.equals("Failed"))
            throw new Exception("Status must be Passed/Failed 27976");
        this.inspectorName = inspectorName;
        this.status = status;
        this.remarks = remarks;
    }

    public String getInspectorName() { return inspectorName; }
    public String getStatus() { return status; }
    public String getRemarks() { return remarks; }
}


