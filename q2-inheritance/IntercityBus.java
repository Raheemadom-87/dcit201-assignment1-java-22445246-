// STUDENT NAME: RAHEEM NORTEI ADOM
// STUDENT ID: 22445246
// QUESTION NUMBER: 2
public class IntercityBus extends Vehicle{
    // The additional property
    private String company;

    // The constructor that intializes both the additional and inherited properties
    public IntercityBus(String registrationNumber, int capacity,double baseFare, String company){
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    // A getter for the additional property
    public String getCompany(){
        return company;
    }

    // We now override getDetails()
    public String getDetails(){
        return super.getDetails() + " | Company: " + company;
    }


}
