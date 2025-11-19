package q2;

import java.util.Date;

public class Booking extends Passenger {
    private Date bookingDate;
    private String seatNumber;
    private String travelClass; // Economy/Business/First

    public Booking(int id, Date created, Date updated,
                   String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail,
                   String flightNumber, String departure, String destination, double baseFare,
                   String pilotName, String licenseNumber, int experienceYears,
                   String crewName, String role, String shift,
                   String passengerName, int age, String gender, String contact,
                   Date bookingDate, String seatNumber, String travelClass) {
        super(id, created, updated, airportName, code, location, airlineName, airlineCode, contactEmail,
              flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears,
              crewName, role, shift, passengerName, age, gender, contact);
        if (bookingDate == null) throw new IllegalArgumentException("bookingDate required");
        if (seatNumber == null || seatNumber.isBlank()) throw new IllegalArgumentException("seatNumber required");
        if (travelClass == null || !(travelClass.equalsIgnoreCase("Economy") ||
                                     travelClass.equalsIgnoreCase("Business") ||
                                     travelClass.equalsIgnoreCase("First")))
            throw new IllegalArgumentException("travelClass must be Economy/Business/First");
        this.bookingDate = bookingDate;
        this.seatNumber = seatNumber;
        this.travelClass = travelClass;
    }

    public Date getBookingDate() { return bookingDate; }
    public String getSeatNumber() { return seatNumber; }
    public String getTravelClass() { return travelClass; }
}