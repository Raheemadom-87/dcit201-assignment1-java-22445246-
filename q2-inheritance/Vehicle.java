// STUDENT NAME: RAHEEM NORTEI ADOM
// STUDENT ID: 22445246
// QUESTION NUMBER: 2
public class Vehicle {
    // We first declare the variables
    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;
    public static final double RATE_PER_KM = 1.50;

    // We now write a constructor for the variables/properties
    public Vehicle(String registrationNumber, int capacity,double baseFare){
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    // We now write the getters
    public final String getRegistrationNumber(){
        return registrationNumber;
    }

    public int getCapacity(){
        return capacity;
    }

    // We now write the calculateFare(double km) method
    public double calculateFare(double km){
        return baseFare + RATE_PER_KM * km;
    }

    // We now write the getDetails() method
    public String getDetails() {
        return "Reg: " + registrationNumber + " | Capacity: " + capacity;
    }

}
