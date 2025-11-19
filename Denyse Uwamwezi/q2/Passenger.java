package q2;

public class Passenger extends CabinCrew {
    private String passengerName;
    private int age; // > 0
    private String gender; // valid list
    private String contact;

    public Passenger(int id, java.util.Date created, java.util.Date updated,
                     String airportName, String code, String location,
                     String airlineName, String airlineCode, String contactEmail,
                     String flightNumber, String departure, String destination, double baseFare,
                     String pilotName, String licenseNumber, int experienceYears,
                     String crewName, String role, String shift,
                     String passengerName, int age, String gender, String contact) {
        super(id, created, updated, airportName, code, location, airlineName, airlineCode, contactEmail,
              flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears,
              crewName, role, shift);
        if (passengerName == null || passengerName.isBlank()) throw new IllegalArgumentException("passengerName required");
        if (age <= 0) throw new IllegalArgumentException("age must be > 0");
        String g = gender == null ? "" : gender.trim().toLowerCase();
        if (!(g.equals("male") || g.equals("female") || g.equals("other"))) throw new IllegalArgumentException("invalid gender");
        if (contact == null || contact.isBlank()) throw new IllegalArgumentException("contact required");
        this.passengerName = passengerName;
        this.age = age;
        this.gender = gender;
        this.contact = contact;
    }

    public String getPassengerName() { return passengerName; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getContact() { return contact; }
}