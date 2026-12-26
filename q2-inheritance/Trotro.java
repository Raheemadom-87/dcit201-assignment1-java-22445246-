// STUDENT NAME: RAHEEM NORTEI ADOM
// STUDENT ID: 22445246
// QUESTION NUMBER: 2
public class Trotro extends Vehicle{
    // The additional property
    private String route;

    // The constructor that initializes the additional and inherited properties
    public Trotro(String registrationNumber, int capacity,double baseFare, String route){
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    // We provide a getter for the property route
    public String getRoute(){
        return route;
    }

    // We now override the calculateFare() method
    @Override
    public double calculateFare(double km){
        return baseFare + (0.80 * km);
    }

    // We now override getDetails()
    @Override
    public String getDetails(){
        return super.getDetails() + " | Route: " + this.route;
    }















}
