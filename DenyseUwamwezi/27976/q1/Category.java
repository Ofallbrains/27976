package q1;

public class Category extends Warehouse {
    private String categoryName;
    private String categoryCode;

    public Category(int id, java.util.Date c, java.util.Date u,
                    String warehouseName, String location, String phone,
                    String categoryName, String categoryCode) {

        super(id, c, u, warehouseName, location, phone);

        if (!categoryCode.matches("[A-Za-z0-9]{3,}"))
            throw new IllegalArgumentException("Category code must be alphanumeric ≥ 3 chars");

        this.categoryName = categoryName;
        this.categoryCode = categoryCode;
    }
}
