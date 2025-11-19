package q4;

public class Invoice extends Inspection {
    private String invoiceNo;
    private double invoiceAmount;

    public Invoice(int id, String orgName, String address, String contactEmail,
                   String deptName, String deptCode,
                   String supplierName, String supplierTIN, String contact,
                   String productName, double unitPrice, int quantity,
                   String poNumber, java.util.Date orderDate,
                   java.util.Date deliveryDate, String deliveredBy,
                   String inspectorName, String status, String remarks,
                   String invoiceNo, double invoiceAmount) throws Exception {
        super(id, orgName, address, contactEmail, deptName, deptCode,
              supplierName, supplierTIN, contact,
              productName, unitPrice, quantity, poNumber, orderDate,
              deliveryDate, deliveredBy, inspectorName, status, remarks);

        if (invoiceAmount <= 0) throw new Exception("Invoice amount must be > 0 27976");
        this.invoiceNo = invoiceNo;
        this.invoiceAmount = invoiceAmount;
    }

    public String getInvoiceNo() { return invoiceNo; }
    public double getInvoiceAmount() { return invoiceAmount; }
}

