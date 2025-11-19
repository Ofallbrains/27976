package q2;

public class Airline extends Airport {
    private String airlineName;
    private String airlineCode;
    private String contactEmail;

    public Airline(int id, java.util.Date created, java.util.Date updated,
                   String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail) {
        super(id, created, updated, airportName, code, location);
        if (airlineName == null || airlineName.isBlank()) throw new IllegalArgumentException("airlineName required");
        if (airlineCode == null || !airlineCode.matches("[A-Za-z]{2,4}")) throw new IllegalArgumentException("airlineCode 2-4 letters");
        if (contactEmail == null || !contactEmail.contains("@") || contactEmail.startsWith("@") || contactEmail.endsWith("@"))
            throw new IllegalArgumentException("invalid contactEmail");
        this.airlineName = airlineName;
        this.airlineCode = airlineCode;
        this.contactEmail = contactEmail;
    }

    public String getAirlineName() { return airlineName; }
    public String getAirlineCode() { return airlineCode; }
    public String getContactEmail() { return contactEmail; }
}
