/*
Assignment number: P1
Name: Aisha alkshari
ID: 2310878
Section: GIT
*/

package finalrent;

public class Flight {

    // Fields
    private String flightNumber; // Flight number
    private String departureCity; // Departure city
    private String arrivalCity; // Arrival city
    private int gateNumber; // Gate number
    private String[][] seatMap; // Seat map
    private int rows; // Number of rows
    private int columns; // Number of columns
    public static int indexFlight = 0; // Static index for flights

    // Constructor
    public Flight(String flightNumber, String departureCity, String arrivalCity, int gateNumber, int rows, int columns) {
        this.flightNumber = flightNumber;
        this.departureCity = departureCity;
        this.arrivalCity = arrivalCity;
        this.gateNumber = gateNumber;
        this.rows = rows;
        this.columns = columns;
        this.seatMap = new String[rows][columns]; // Initialize seatMap here
    }

    // Getter for rows
    public int getRows() {
        return rows;
    }

    // Setter for rows
    public void setRows(int rows) {
        this.rows = rows;
    }

    // Getter for columns
    public int getColumns() {
        return columns;
    }

    // Setter for columns
    public void setColumns(int columns) {
        this.columns = columns;
    }

    // Default constructor
    public Flight() {
        incIndxFligth(); // Increment index for flights
    }

    // Getter for flightNumber
    public String getFlightNumber() {
        return flightNumber;
    }

    // Getter for departureCity
    public String getDepartureCity() {
        return departureCity;
    }

    // Getter for arrivalCity
    public String getArrivalCity() {
        return arrivalCity;
    }

    // Getter for gateNumber
    public int getGateNumber() {
        return gateNumber;
    }

    // Getter for seatMap
    public String getSeatMap() {
        StringBuilder sb = new StringBuilder();
        sb.append("************************************\n");
        sb.append(" Row");
        for (int i = 0; i < columns; i++) {
            sb.append(String.format("%15s", (char) ('a' + i))); // Append column labels
        }
        sb.append("\n");
        for (int i = 0; i < rows; i++) {
            sb.append(String.format("%4d", i)); // Append row number
            for (int j = 0; j < columns; j++) {
                if (seatMap[i][j].equals("0")) {
                    sb.append(String.format("%15s", "O")); // If seat is empty, append "O"
                } else {
                    sb.append(String.format("%15s", seatMap[i][j])); // Otherwise, append passenger ID
                }
            }
            sb.append("\n");
        }
        return sb.toString(); // Return seat map
    }

    // Setter for flightNumber
    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    // Setter for departureCity
    public void setDepartureCity(String departureCity) {
        this.departureCity = departureCity;
    }

    // Setter for arrivalCity
    public void setArrivalCity(String arrivalCity) {
        this.arrivalCity = arrivalCity;
    }

    // Setter for gateNumber
    public void setGateNumber(int gateNumber) {
        this.gateNumber = gateNumber;
    }

    // Method to initialize the seat map with empty seats
    public void initializeSeatMap(int rows, int columns) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                seatMap[i][j] = "0"; // Initialize each seat as empty
            }
        }
    }

    // Getter for indexFlight
    public static int getIndexFlight() {
        return indexFlight;
    }

    // Method to increment indexFlight
    public static void incIndxFligth() {
        indexFlight++; // Increment index for flights
    }

    // Method to check if a seat is available
    public boolean bookSeat(int row, int column, String passengerID) {
        if (isSeatAvailable(row, column)) {
            seatMap[row][column] = passengerID; // Book the seat with passenger ID
            return true;
        }
        return false;
    }

    // Method to check if a seat is available
    public boolean isSeatAvailable(int row, int column) {
        // Check if row and column indices are within bounds
        if (row < 0 || row >= rows || column < 0 || column >= columns) {
            // Indices are out of bounds, seat is not available
            return false;
        }
        // Check if the seat is available (i.e., equals "0")
        return seatMap[row][column].equals("0");
    }

    // Method to represent Flight object as a string
    @Override
    public String toString() {
        return "Flight{"
                + "flightNumber='" + flightNumber + '\''
                + ", departureCity='" + departureCity + '\''
                + ", arrivalCity='" + arrivalCity + '\''
                + ", gateNumber=" + gateNumber
                + '}';
    }

}

