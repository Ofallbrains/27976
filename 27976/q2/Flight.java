package q2;

public class Flight extends Airline {
    private String flightNumber;
    private String departure;
    private String destination;
    private double baseFare;

    public Flight(int id, java.util.Date created, java.util.Date updated,
                  String airportName, String code, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare) {
        super(id, created, updated, airportName, code, location, airlineName, airlineCode, contactEmail);
        if (flightNumber == null || flightNumber.isBlank()) throw new IllegalArgumentException("flightNumber required");
        if (departure == null || departure.isBlank()) throw new IllegalArgumentException("departure required");
        if (destination == null || destination.isBlank()) throw new IllegalArgumentException("destination required");
        if (baseFare <= 0) throw new IllegalArgumentException("baseFare must be > 0");
        this.flightNumber = flightNumber;
        this.departure = departure;
        this.destination = destination;
        this.baseFare = baseFare;
    }

    public String getFlightNumber() { return flightNumber; }
    public String getDeparture() { return departure; }
    public String getDestination() { return destination; }
    public double getBaseFare() { return baseFare; }
}
