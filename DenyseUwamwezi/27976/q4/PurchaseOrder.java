package q4;

import java.util.Date;


public class PurchaseOrder extends Product {
    private String poNumber;
    private Date orderDate;
    private double totalAmount;

    public PurchaseOrder(int id, String orgName, String address, String contactEmail,
                         String deptName, String deptCode,
                         String supplierName, String supplierTIN, String contact,
                         String productName, double unitPrice, int quantity,
                         String poNumber, Date orderDate) throws Exception {
        super(id, orgName, address, contactEmail, deptName, deptCode, supplierName, supplierTIN, contact,
              productName, unitPrice, quantity);
        if (orderDate == null) throw new Exception("Order date cannot be null 27976");
        this.poNumber = poNumber;
        this.orderDate = orderDate;
        this.totalAmount = unitPrice * quantity;
        if (totalAmount <= 0) throw new Exception("Total amount must be > 0 27976");
    }

    public String getPoNumber() { return poNumber; }
    public Date getOrderDate() { return orderDate; }
    public double getTotalAmount() { return totalAmount; }
}

