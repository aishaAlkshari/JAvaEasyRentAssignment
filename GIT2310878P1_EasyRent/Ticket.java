/*
Assignment number: P1
Name: Aisha alkshari
ID: 2310878
Section: GIT
*/

package finalrent;

public class Ticket {

    // Fields
    private static int reservationNumber = 100; // Initial reservation number
    private int reservationConfirmationNumber; // Reservation confirmation number
    private Flight flight; // Associated flight
    private Passenger passenger; // Associated passenger
    private String seatNumber; // Seat number
    private int seatRow; // Seat row
    private String classType; // Class type
    public static int indexTicket = 0; // Static index for tickets

    // Constructor
    public Ticket(Flight flight, Passenger passenger, String seatNumber, int seatRow, String classType) {
        this.flight = flight; // Initialize flight
        this.passenger = passenger; // Initialize passenger
        this.seatNumber = seatNumber; // Initialize seat number
        this.seatRow = seatRow; // Initialize seat row
        this.classType = classType; // Initialize class type
        this.reservationConfirmationNumber = reservationNumber; // Incrementing reservation number
    }

    // Default constructor
    public Ticket() {
        incIndxFligth(); // Increment index for tickets
    }

    // Getter for indexTicket
    public static int getIndexFlight() {
        return indexTicket; // Get index for tickets
    }

    // Method to increment indexTicket
    public static void incIndxFligth() {
        indexTicket++; // Increment index for tickets
    }

    // Method to increase reservationNumber
    public static void increase() {
        reservationNumber++; // Increment reservation number
    }

    // Setter for indexTicket
    public void setIndexTicket(int indexTicket) {
        this.indexTicket = indexTicket; // Set index for tickets
    }

    // Getter for flight
    public Flight getFlight() {
        return flight; // Get associated flight
    }

    // Getter for passenger
    public Passenger getPassenger() {
        return passenger; // Get associated passenger
    }

    // Getter for seatNumber
    public String getSeatNumber() {
        return seatNumber; // Get seat number
    }

    // Getter for seatRow
    public int getSeatRow() {
        return seatRow; // Get seat row
    }

    // Getter for classType
    public String getClassType() {
        return classType; // Get class type
    }

    // Getter for reservationConfirmationNumber
    public int getReservationConfirmationNumber() {
        return reservationConfirmationNumber; // Get reservation confirmation number
    }

    // Setter for reservationConfirmationNumber
    public void setReservationConfirmationNumber(int reservationNumber) {
        this.reservationNumber = reservationNumber; // Set reservation confirmation number
        this.reservationNumber++; // Increment reservation number
    }

    // Setter for flight
    public void setFlight(Flight flight) {
        this.flight = flight; // Set associated flight
    }

    // Setter for passenger
    public void setPassenger(Passenger passenger) {
        this.passenger = passenger; // Set associated passenger
    }

    // Setter for seatNumber
    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber; // Set seat number
    }

    // Setter for seatRow
    public void setSeatRow(int seatRow) {
        this.seatRow = seatRow; // Set seat row
    }

    // Setter for classType
    public void setClassType(String classType) {
        this.classType = classType; // Set class type
    }

    // Method to represent Ticket object as a string
    @Override
    public String toString() {
        return "Ticket{"
                + "reservationConfirmationNumber=" + reservationNumber
                + ", flight=" + flight
                + ", passenger=" + passenger
                + ", seatNumber='" + seatNumber + '\''
                + ", seatRow=" + seatRow
                + ", classType='" + classType + '\''
                + '}';
    }
}
