package q5;

public class Institution extends Entity {
    protected String institutionName;
    protected String code;
    protected String address;

    public Institution(int id, String institutionName, String code, String address) throws Exception {
        super(id);
        if (code.length() < 3) throw new Exception("Code must be at least 3 chars 27976");
        this.institutionName = institutionName;
        this.code = code;
        this.address = address;
    }
}
