package q1;

public class StockItem extends Product {
    private int quantityAvailable;
    private int reorderLevel;

    public StockItem(int id, java.util.Date c, java.util.Date u,
                     String warehouseName, String location, String phone,
                     String categoryName, String categoryCode,
                     String supplierName, String supplierEmail, String supplierPhone,
                     String productName, double unitPrice, int stockLimit,
                     int quantityAvailable, int reorderLevel) {

        super(id, c, u, warehouseName, location, phone,
              categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
              productName, unitPrice, stockLimit);

        if (quantityAvailable < 0 || reorderLevel < 0)
            throw new IllegalArgumentException("Values cannot be negative");

        this.quantityAvailable = quantityAvailable;
        this.reorderLevel = reorderLevel;
    }
}
