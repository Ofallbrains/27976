package q1;

public class Supplier extends Category {
    private String supplierName;
    private String supplierEmail;
    private String supplierPhone;

    public Supplier(int id, java.util.Date c, java.util.Date u,
                    String warehouseName, String location, String phone,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone) {

        super(id, c, u, warehouseName, location, phone, categoryName, categoryCode);

        if (!supplierEmail.contains("@"))
            throw new IllegalArgumentException("Invalid email");

        if (!supplierPhone.matches("\\d{10}"))
            throw new IllegalArgumentException("Invalid phone number");

        this.supplierName = supplierName;
        this.supplierEmail = supplierEmail;
        this.supplierPhone = supplierPhone;
    }
}

