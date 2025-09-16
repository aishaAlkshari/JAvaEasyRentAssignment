/*
Assignment number: P1
Name: Aisha alkshari
ID: 2310878
Section: GIT
*/

package finalrent;

public class Passenger {

    // Fields
    private String passportNumber; // Passport number
    private String name; // Passenger name

    // Constructor
    public Passenger(String passportNumber, String name) {
        this.passportNumber = passportNumber; // Initialize passport number
        this.name = name; // Initialize name
    }

    // Static field
    private static int indxPassenger;

    // Default constructor
    public Passenger() {
        incIndxPassenger(); // Increment index for passengers
    }

    // Getter for indxPassenger
    public static int getIndxPassenger() {
        return indxPassenger; // Get index for passengers
    }

    // Method to increment indxPassenger
    public static void incIndxPassenger() {
        indxPassenger++; // Increment index for passengers
    }

    // Getter for passportNumber
    public String getPassportNumber() {
        return passportNumber; // Get passport number
    }

    // Getter for name
    public String getName() {
        return name; // Get name
    }

    // Setter for passportNumber
    public void setPassportNumber(String passportNumber) {
        this.passportNumber = passportNumber; // Set passport number
    }

    // Setter for name
    public void setName(String name) {
        this.name = name; // Set name
    }

    // toString method to represent Passenger object as a string
    @Override
    public String toString() {
        return "Passenger{"
                + "passportNumber='" + passportNumber + '\''
                + ", name='" + name + '\''
                + '}';
    }
}

