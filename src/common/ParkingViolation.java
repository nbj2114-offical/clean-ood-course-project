package common;

public class ParkingViolation {

    private String timestamp;
    private int fine;
    private String description;
    private String vehicleId;
    private String state;
    private String ticketNumber;
    private String zip;

    public ParkingViolation(String timestamp, int fine, String description,
                            String vehicleId, String state, String ticketNumber,
                            String zip) {
        this.timestamp = timestamp;
        this.fine = fine;
        this.description = description;
        this.vehicleId = vehicleId;
        this.state = state;
        this.ticketNumber = ticketNumber;
        this.zip = zip;
    }
    //adding getter methods so I can return the results in ParkingFinePerZipCode
    public String getState() {
        return state;
    }

    public String getZip() {
        return zip;
    }

    public int getFine() {
        return fine;
    }

    @Override
    public String toString() {
        return ticketNumber + " | " + vehicleId + " | " + description +
                " | $" + fine + " | " + timestamp;
    }
}

