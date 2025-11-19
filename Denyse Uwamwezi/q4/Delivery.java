package q4;

import java.util.Date;


public class Delivery extends PurchaseOrder {
    private Date deliveryDate;
    private String deliveredBy;

    public Delivery(int id, String orgName, String address, String contactEmail,
                    String deptName, String deptCode,
                    String supplierName, String supplierTIN, String contact,
                    String productName, double unitPrice, int quantity,
                    String poNumber, Date orderDate,
                    Date deliveryDate, String deliveredBy) throws Exception {
        super(id, orgName, address, contactEmail, deptName, deptCode, supplierName, supplierTIN, contact,
              productName, unitPrice, quantity, poNumber, orderDate);
        if (deliveryDate == null || deliveredBy.isEmpty())
            throw new Exception("Delivery info cannot be null 27976");
        this.deliveryDate = deliveryDate;
        this.deliveredBy = deliveredBy;
    }

    public Date getDeliveryDate() { return deliveryDate; }
    public String getDeliveredBy() { return deliveredBy; }
}

