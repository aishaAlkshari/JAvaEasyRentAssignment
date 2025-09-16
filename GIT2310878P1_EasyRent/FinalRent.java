/*
Assignment number: P1
Name: Aisha alkshari
ID: 2310878
Section: GIT
*/

package finalrent;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import static java.lang.Math.round;
import java.util.Scanner;


public class FinalRent {

    public static void main(String[] args) throws FileNotFoundException {
        final int MAX_TICKET = 100;

        File inputPF = new File("flight_passenger.txt");
        File input = new File("inputCommands.txt");
        File output = new File("output.txt");
        PrintWriter pw = new PrintWriter(output);
        Scanner inPF = new Scanner(inputPF);
        Scanner in = new Scanner(input);

        int numberOfFlights = inPF.nextInt();
        int NumberOfPassengers = inPF.nextInt();
        Flight flights[] = new Flight[numberOfFlights];
        Passenger passengers[] = new Passenger[NumberOfPassengers];
        Ticket tickets[] = new Ticket[MAX_TICKET];
      
        // Process each command from the input file
        while (inPF.hasNextLine()) {
            // Split each line into individual command and arguments
            String[] command = inPF.nextLine().split(" ");
            // Execute the appropriate command based on the first element of the command array
            switch (command[0]) {
                case "AddFlight":
                    addFlight(command, inPF, numberOfFlights, pw, flights);
                    break;
                case "AddPassenger":
                    addPassenger(command, inPF, NumberOfPassengers, pw, passengers);
                    break;
                default:
                    break;
            }
        }
        pw.println();
        while (in.hasNextLine()) {
            // Split each line into individual command and arguments
            String[] command = in.nextLine().split(" ");
            // Execute the appropriate command based on the first element of the command array
            switch (command[0]) {
                case "BookTicket":
                    bookTicket(pw, command, flights, tickets, passengers);
                    break;
                case "GenerateInvoice":
                    generateTicketInvoice(pw, tickets, command);
                    break;
                case "GenerateIFlightnvoice":
                    generateFlightInvoice( pw, command, flights, tickets);
                    break;
                default:
                    break;
            }
        }
        inPF.close();
        in.close();
        // Close the PrintWriter
        pw.close();
    }

    public static void bookTicket(PrintWriter pw, String[] command, Flight[] flights, Ticket[] tickets, Passenger[] passengers) {
        Ticket ticket = new Ticket();
        Flight flight = new Flight();
        Passenger passenger = new Passenger();
        String passportNumber = command[1];
        int indx = SearchPassenger(passengers, passportNumber);
        String flightNumber = command[2];
        int seatRow = Integer.parseInt(command[3]) - 1; 
        int seatColumn = (int) (command[4].charAt(0)) - 65; 
        String classType = command[5];
        int indxFlight = SearchFlights(flights, flightNumber);
        pw.println("*********************BookTicket**************************");

        if (indx != -1) {
            if (indxFlight != -1) {
                if (flights[indxFlight].isSeatAvailable(seatRow, seatColumn)) {
                    ticket = new Ticket(flight, passenger, String.valueOf(seatRow + 1) + (char) (seatColumn + 65), seatRow, classType);
                    ticket.setReservationConfirmationNumber(ticket.getReservationConfirmationNumber());
                    ticket.setPassenger(passengers[indx]);
                    ticket.setFlight(flights[indxFlight]);
                    ticket.setSeatRow(seatRow);
                    ticket.setSeatNumber( String.valueOf(seatRow + 1) + (char) (seatColumn + 65)); // Converting back to seat number format
                    ticket.setClassType(classType);
                    flights[indxFlight].bookSeat(seatRow, seatColumn, passportNumber); // Booking the seat
                    int index = Ticket.getIndexFlight() - 1;
                    //use for loop to save the Ticket in the TicketArray
                    for (int i = index; i < tickets.length; i++) {
                        tickets[index] = ticket;
                        break;
                    }

                    pw.println("\nSeat booked successfully.");
                    pw.println("Ticket Information: ");
                    pw.println("Reservation Confirmation Number= " + ticket.getReservationConfirmationNumber()
                            + ", Flight Number=" + ticket.getFlight().getFlightNumber()                 
                           + ", Passenger Name= " + passengers[indx].getName()
                            + ", Seat Number= " + ticket.getSeatNumber()
                            + " , classType= " + classType + "\n");
                } else {
                    pw.print("\nSeat " + (seatRow + 1) + (char) (seatColumn + 65) + " is already Reserved Or Not found\n");
                }
            } else {
                pw.println("\nFlight " + flightNumber + " Not Found\n");
            }
        } else {
            pw.println("\nPassenger with Passport number " + passportNumber + " is not Registered\n");
        }
    }

    public static void addFlight(String[] command, Scanner inPF, int numberOfFlights, PrintWriter print, Flight[] flights) {
        Flight flight = new Flight();
        flight.setFlightNumber(command[1]);
        flight.setDepartureCity(command[2]);
        flight.setArrivalCity(command[3]);
        flight.setGateNumber(Integer.parseInt(command[4]));
        flight.setRows(Integer.parseInt(command[5]));
        flight.setColumns(Integer.parseInt(command[6]));
        flight = new Flight(command[1], command[2], command[3], Integer.parseInt(command[4]), Integer.parseInt(command[5]), Integer.parseInt(command[6]));
        flight.initializeSeatMap(flight.getRows(), flight.getColumns());
        int indx = Flight.getIndexFlight() - 1;
        //use for loop to save the flight in the FlightArray
        for (int i = indx; i < flights.length; i++) {
            flights[indx] = flight;
            break;
        }
        print.println("Flight " + flight.getFlightNumber() + " added successfully");
    }

    public static void addPassenger(String[] command, Scanner inPF, int NumberOfPassengers, PrintWriter print, Passenger[] passengers) {
        Passenger passenger = new Passenger();
        passenger.setPassportNumber(command[1]);
        passenger.setName(command[2]);
        int indx = Passenger.getIndxPassenger() - 1;
        for (int i = indx; i < passengers.length; i++) {
            passengers[indx] = passenger;
            break;
        }
        print.println("Passenger " + passenger.getName() + " added successfully");
    }

    public static void generateFlightInvoice(PrintWriter pw, String[] command, Flight[] flights, Ticket[] tickets) {
    pw.println("\n*********************Generate Flight Invoice**************************");

    String flightNumber = command[1]; 
    boolean foundFlight = false;

    for (int i = 0; i < flights.length; i++) {
        Flight flight = flights[i];
        if (flight != null && flight.getFlightNumber().equals(flightNumber)) {
            foundFlight = true;
            pw.println("\nSeat Plane for flight " + flightNumber + " is:");
            pw.println(flight.getSeatMap());

            double totalInvoicePrice = 0.0;

            for (int j = 0; j < tickets.length; j++) {
                Ticket ticket = tickets[j];
                if (ticket != null && ticket.getFlight() != null && ticket.getFlight().equals(flight)) {
                    pw.println("\nTicket Information:");
                    pw.println("Reservation Confirmation Number= " + ticket.getReservationConfirmationNumber());
                    pw.print(" Flight Number= " + flightNumber);
                    pw.print(" Passenger Name= " + ticket.getPassenger().getName());
                    pw.println("Seat Number= " + ticket.getSeatNumber());
                    pw.print(" Class Type= " + ticket.getClassType());
                    double totalPrice = calculateTotalPrice(ticket);
                    totalInvoicePrice += totalPrice;
                }
            }
                pw.println("\nTotal Invoice price =" + totalInvoicePrice);
            

            // Exit loop since we found the flight
            break;
        }
    }

    if (!foundFlight) {
        pw.println("\nFlight Not Found or No Ticket booked for this flight");
    }
}

 

    public static void generateTicketInvoice(PrintWriter pw, Ticket[] tickets, String[] command) {
    boolean found = false;
    for (Ticket ticket : tickets) {
        if (ticket != null && Integer.parseInt(command[1]) == ticket.getReservationConfirmationNumber()) {
            pw.println("\n*********************Generate Ticket Invoice**************************");
            pw.println("\nTicket Information:");
            pw.print("Reservation Confirmation Number= " + ticket.getReservationConfirmationNumber());
            pw.print(", Flight Number= " + ticket.getFlight().getFlightNumber());
            pw.print(", Passenger Name= " + ticket.getPassenger().getName());
            pw.print(", Seat Number= " + ticket.getSeatNumber());
            pw.println(", Class Type= " + ticket.getClassType());
            double totalPrice = calculateTotalPrice(ticket);
            pw.println("Total ticket price = " + totalPrice);
            found = true;
            break;
        }
    }
    if (!found) {
        pw.println("\n*********************Generate Ticket Invoice**************************");
        pw.println("\nReservation Number is not available");
    }
}

private static double calculateTotalPrice(Ticket ticket) {
    final double BASE_PRICE = 2000.0;
    double totalPrice = BASE_PRICE;

    // Apply price multipliers based on ticket class
    switch (ticket.getClassType()) {
        case "EconomyClass":
            totalPrice *= 1.0; // No multiplier for Economy Class
            break;
        case "BusinessClass":
            totalPrice *= 3.0; // 200% increase for Business Class
            break;
        case "FirstClass":
            totalPrice *= 5.0; // 400% increase for First Class
            break;
        default:
            break;
    }

    // Apply a 20% discount for flights arriving at JED
    if (ticket.getFlight().getArrivalCity().equals("JED")) {
        totalPrice *= 0.8; // Apply 20% discount
    }

    return round(totalPrice * 1.15);
}

    public static int SearchPassenger(Passenger[] passenger, String passportNumber) {
        for (int i = 0; i < passenger.length; i++) {
            Passenger passengers = passenger[i];
            if (passenger != null && passengers.getPassportNumber().equals(passportNumber)) {
                return i;
            }
        }
        return -1;
    }

    public static int SearchFlights(Flight[] flights, String flightNumber) {
        for (int i = 0; i < flights.length; i++) {
            Flight flight = flights[i];
            if (flight != null && flight.getFlightNumber().equals(flightNumber)) {
                return i;
            }
        }
        return -1;
    }

}

