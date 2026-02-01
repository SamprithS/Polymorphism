import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Flight economyFlight = new Flight("VXE101", "New York", "London", 150);
        Flight businessFlight = new BusinessFlight("VXE102", "New York", "London", 12, true);

        System.out.println("Welcome to Voxeya!");
        System.out.println("==========================================");

        economyFlight.displayFlightDetails();
        System.out.println("\n------------------------------------------");

        businessFlight.displayFlightDetails();
        System.out.println("\n===========================================");

        System.out.println("Enter a flight number to book (VXE101 or VXE102): ");
        String flightChoice = scanner.next();

        Flight selectedFlight;

        if("VXE101".equals(flightChoice)){
            selectedFlight = economyFlight;
        } else if ("VXE102".equals(flightChoice)) {
            selectedFlight = businessFlight;
        } else {
            System.out.println("Invalid flight choice.");
            scanner.close();
            return;
        }

        System.out.println("\nHow many seats would you like to book? ");
        int seatsToBook = scanner.nextInt();

        boolean bookingSuccessful = selectedFlight.bookSeats(seatsToBook);

        if(bookingSuccessful){
            System.out.println("Booking successful! Remaining seats: " + selectedFlight.getAvailableSeats());
        } else {
            System.out.println("Booking failed. Not enough seats or booking rule violated.");
        }

        scanner.close();
    }
}