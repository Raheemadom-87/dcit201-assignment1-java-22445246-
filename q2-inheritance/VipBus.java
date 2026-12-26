// STUDENT NAME: RAHEEM NORTEI ADOM
// STUDENT ID: 22445246
// QUESTION NUMBER: 2
public class VipBus extends IntercityBus {
    // The additional property
    private boolean hasWifi;

    // A constructor that initializes all the inherited variable form both
    // parents and the additional property
    public VipBus(String registrationNumber, int capacity,double baseFare, String company, boolean hasWifi){
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    // We now override the calculateFare()
    @Override
    public double calculateFare(double km){
        return super.calculateFare(km) * 1.5;
    }

    // We now override getDetails() to show whether it has Wi-Fi
    @Override
    public String getDetails(){
        String wifiStatus = hasWifi ? "Yes" : "No";
        return super.getDetails() + " | Wi-Fi available: " + wifiStatus;
    }







}
