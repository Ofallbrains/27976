package q4;

import java.util.Date;
import java.util.List;

public final class ProcurementReport extends Invoice {
    private Date reportDate;
    private double summary;

    public ProcurementReport(int id, String orgName, String address, String contactEmail,
                             String deptName, String deptCode,
                             String supplierName, String supplierTIN, String contact,
                             String productName, double unitPrice, int quantity,
                             String poNumber, java.util.Date orderDate,
                             java.util.Date deliveryDate, String deliveredBy,
                             String inspectorName, String status, String remarks,
                             List<Invoice> invoices) throws Exception {
        super(id, orgName, address, contactEmail, deptName, deptCode,
              supplierName, supplierTIN, contact,
              productName, unitPrice, quantity, poNumber, orderDate,
              deliveryDate, deliveredBy, inspectorName, status, remarks,
              "N/A", 0); // placeholder

        reportDate = new Date();
        summary = 0;
        for (Invoice inv : invoices) {
            summary += inv.getInvoiceAmount();
        }
    }

    public void calculateTotal() {
        System.out.println("Report Date: " + reportDate + " 27976");
        System.out.println("Total Invoice Amount: " + summary + " 27976");
    }
}


