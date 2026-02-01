public class BusinessFlight extends Flight{
    private boolean hasLoungeAccess;

    public BusinessFlight(String flightNumber, String origin, String destination, int availableSeats, boolean hasLoungeAccess){
        super(flightNumber, origin, destination, availableSeats);
        this.hasLoungeAccess = hasLoungeAccess;
    }

    public boolean isHasLoungeAccess() {
        return hasLoungeAccess;
    }

    @Override
    public boolean bookSeats(int numberOfSeats) {
        if(numberOfSeats > 1){
            System.out.println("Business flights can only book one seat at a time");
            return false;
        }
        return super.bookSeats(numberOfSeats);
    }

    @Override
    public void displayFlightDetails(){
        System.out.println("Business flight " + getFlightNumber() + ": From " + getOrigin() + " to " + getDestination());
        System.out.println("Premium Available Seats: " + getAvailableSeats());
        System.out.println("Lounge Access Included: " + isHasLoungeAccess());
    }

}
