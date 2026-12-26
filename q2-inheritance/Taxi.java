// STUDENT NAME: RAHEEM NORTEI ADOM
// STUDENT ID: 22445246
// QUESTION NUMBER: 2
public class Taxi extends Vehicle{
    // The additional properties
    private boolean airConditioned;

    // We now write the constructor
    public Taxi(String registrationNumber,double baseFare, boolean airConditioned){
        super(registrationNumber,4, baseFare); // Capacity is always 4 for a taxi
        this.airConditioned = airConditioned;
    }

    public boolean isAirConditioned(){
        return airConditioned;
    }

    // A method for increasing the vehicle fare when if air-conditioned
    @Override
    public double calculateFare(double km){
        double standardFare = super.calculateFare(km);
        if(airConditioned){
            return standardFare * 1.20;
        }
        return standardFare;
    }

    // Details for taxis with A/C
    @Override
    public String getDetails(){
        String acStatus = airConditioned ? "Yes" : "No";
        return super.getDetails() + " | Air Condition: " + acStatus;
    }

    // We attempt overriding the getRegistrationNumber() method
    // @Override
    //public String getRegistrationNumber(){
        //return registrationNumber;
    //}






}
