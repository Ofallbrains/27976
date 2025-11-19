package q2;

import java.util.Date;
import java.util.UUID;

public final class Ticket extends Payment {
    private String ticketNumber;
    private Date issueDate;

    public Ticket(int id, Date created, Date updated,
                  String airportName, String code, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare,
                  String pilotName, String licenseNumber, int experienceYears,
                  String crewName, String role, String shift,
                  String passengerName, int age, String gender, String contact,
                  Date bookingDate, String seatNumber, String travelClass,
                  Date paymentDate, String paymentMethod, double amountPaid,
                  String ticketNumber, Date issueDate) {
        super(id, created, updated, airportName, code, location, airlineName, airlineCode, contactEmail,
              flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears,
              crewName, role, shift, passengerName, age, gender, contact, bookingDate, seatNumber, travelClass,
              paymentDate, paymentMethod, amountPaid);
        if (ticketNumber == null || ticketNumber.isBlank()) {
            this.ticketNumber = UUID.randomUUID().toString();
        } else {
            this.ticketNumber = ticketNumber;
        }
        if (issueDate == null) throw new IllegalArgumentException("issueDate required");
        this.issueDate = issueDate;
    }

    public String getTicketNumber() { return ticketNumber; }
    public Date getIssueDate() { return issueDate; }

    public double calculateFare(double taxes, double discounts) {
        double baseFare = getBaseFare();
        double fare = baseFare + taxes - discounts;
        if (fare < 0) fare = 0;
        return fare;
    }

    public String generateTicketSummary() {
        return "Ticket#: " + ticketNumber +
               "\nPassenger: " + getPassengerName() +
               "\nFlight: " + getFlightNumber() + " (" + getDeparture() + "→" + getDestination() + ")" +
               "\nClass: " + getTravelClass() + " Seat: " + getSeatNumber() +
               "\nIssue Date: " + issueDate;
    }
}