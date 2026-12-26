package dev.estebanbugs.apireservationsflight.exceptions;

public class FlightException extends RuntimeException {

    private String description;

    public FlightException(String description) {
        super(description);
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
