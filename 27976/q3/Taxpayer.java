package q3;

public class Taxpayer extends Taxcategory {
    protected String tin;
    protected String taxpayerName;
    protected String address;

    public Taxpayer(int id, String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address)
            throws TaxDataException {
        super(id, authorityName, region, email, categoryName, rate, code);

        if (tin.length() != 9 || !tin.matches("\\d+")) 
            throw new TaxDataException("TIN must be 9 digits");
        if (taxpayerName.isEmpty() || address.isEmpty())
            throw new TaxDataException("Fields cannot be empty");

        this.tin = tin;
        this.taxpayerName = taxpayerName;
        this.address = address;
    }
}

