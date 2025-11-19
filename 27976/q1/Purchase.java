package q1;

import java.util.Date;

public class Purchase extends StockItem {
    private Date purchaseDate;
    private int purchasedQuantity;
    private String supplierNameInput;

    public Purchase(int id, Date c, Date u,
                    String warehouseName, String location, String phone,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone,
                    String productName, double unitPrice, int stockLimit,
                    int qty, int reorder,
                    Date purchaseDate, int purchasedQuantity, String supplierNameInput) {

        super(id, c, u, warehouseName, location, phone,
              categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
              productName, unitPrice, stockLimit, qty, reorder);

        if (purchaseDate == null) throw new IllegalArgumentException("Date cannot be null");
        if (purchasedQuantity <= 0) throw new IllegalArgumentException("Quantity must be > 0");

        this.purchaseDate = purchaseDate;
        this.purchasedQuantity = purchasedQuantity;
        this.supplierNameInput = supplierNameInput;
    }
}
