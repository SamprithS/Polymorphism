public class Flight {
    private String flightNumber;
    private String origin;
    private String destination;
    private int availableSeats;

    public Flight(String flightNumber, String origin, String destination, int availableSeats){
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.availableSeats = availableSeats;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public boolean bookSeats(int numberOfSeats){
        if(availableSeats >= numberOfSeats){
            availableSeats -= numberOfSeats;
            return true;
        }else{
            return false;
        }
    }

    public void displayFlightDetails(){
        System.out.println("Flight " + getFlightNumber() + ": From " + getOrigin() + " to " + getDestination());
        System.out.println("Available Seats: " + getAvailableSeats());
    }

}
