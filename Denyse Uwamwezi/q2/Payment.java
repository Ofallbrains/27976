package q2;

import java.util.Date;

public class Payment extends Booking {
    private Date paymentDate;
    private String paymentMethod;
    private double amountPaid; // > 0

    public Payment(int id, Date created, Date updated,
                   String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail,
                   String flightNumber, String departure, String destination, double baseFare,
                   String pilotName, String licenseNumber, int experienceYears,
                   String crewName, String role, String shift,
                   String passengerName, int age, String gender, String contact,
                   java.util.Date bookingDate, String seatNumber, String travelClass,
                   Date paymentDate, String paymentMethod, double amountPaid) {
        super(id, created, updated, airportName, code, location, airlineName, airlineCode, contactEmail,
              flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears,
              crewName, role, shift, passengerName, age, gender, contact, bookingDate, seatNumber, travelClass);
        if (paymentDate == null) throw new IllegalArgumentException("paymentDate required");
        if (paymentMethod == null || paymentMethod.isBlank()) throw new IllegalArgumentException("paymentMethod required");
        if (amountPaid <= 0) throw new IllegalArgumentException("amountPaid must be > 0");
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
        this.amountPaid = amountPaid;
    }

    public Date getPaymentDate() { return paymentDate; }
    public String getPaymentMethod() { return paymentMethod; }
    public double getAmountPaid() { return amountPaid; }
}
