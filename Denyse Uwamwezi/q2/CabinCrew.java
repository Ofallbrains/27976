package q2;

public class CabinCrew extends Pilot {
    private String crewName;
    private String role;
    private String shift; 

    public CabinCrew(int id, java.util.Date created, java.util.Date updated,
                     String airportName, String code, String location,
                     String airlineName, String airlineCode, String contactEmail,
                     String flightNumber, String departure, String destination, double baseFare,
                     String pilotName, String licenseNumber, int experienceYears,
                     String crewName, String role, String shift) {
        super(id, created, updated, airportName, code, location, airlineName, airlineCode, contactEmail,
              flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears);
        if (crewName == null || crewName.isBlank()) throw new IllegalArgumentException("crewName required");
        if (role == null || role.isBlank()) throw new IllegalArgumentException("role required");
        if (shift == null || !(shift.equalsIgnoreCase("Day") || shift.equalsIgnoreCase("Night")))
            throw new IllegalArgumentException("shift must be Day or Night");
        this.crewName = crewName;
        this.role = role;
        this.shift = shift;
    }

    public String getCrewName() { return crewName; }
    public String getRole() { return role; }
    public String getShift() { return shift; }
}