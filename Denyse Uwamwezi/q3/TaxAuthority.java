package q3;

public class TaxAuthority extends Entity {
    protected String authorityName;
    protected String region;
    protected String email;

    public TaxAuthority(int id, String authorityName, String region, String email)
            throws TaxDataException {
        super(id);

        if (!email.contains("@")) throw new TaxDataException("Invalid email");

        this.authorityName = authorityName;
        this.region = region;
        this.email = email;
    }
}


