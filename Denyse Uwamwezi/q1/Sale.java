package q1;

import java.util.Date;

public class Sale extends Purchase {
    private Date saleDate;
    private int soldQuantity;
    private String customerName;

    public Sale(int id, Date c, Date u,
                String warehouseName, String location, String phone,
                String categoryName, String categoryCode,
                String supplierName, String supplierEmail, String supplierPhone,
                String productName, double unitPrice, int stockLimit,
                int qty, int reorder, Date pDate, int pQty, String pSupplier,
                Date saleDate, int soldQuantity, String customerName) {

        super(id, c, u, warehouseName, location, phone,
              categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
              productName, unitPrice, stockLimit,
              qty, reorder, pDate, pQty, pSupplier);

        if (saleDate == null) throw new IllegalArgumentException("Sale date invalid");
        if (soldQuantity <= 0) throw new IllegalArgumentException("Sold qty must be > 0");

        this.saleDate = saleDate;
        this.soldQuantity = soldQuantity;
        this.customerName = customerName;
    }
}
