// STUDENT NAME: RAHEEM NORTEI ADOM
// STUDENT ID: 22445246
// QUESTION NUMBER: 2
public class VehicleTest {
// We first creat one object of each variable type
Trotro trotro = new Trotro("GR-1234-24",15,5.00,"Legon to Madina");
Taxi taxi = new Taxi("GR-5678-24",10.00,true);
IntercityBus intercitybus = new IntercityBus("GR-1111-24",50,20.00,"VIP Jeoun");
VipBus vipbus = new VipBus("GT-111-24",45,25.00,"VIP Jeoun",true);

// We now store these objects in a Vehicle[] array
    Vehicle[] vehicles = {trotro,taxi,intercitybus,vipbus};


    public void main(String[] args){
        // We now need to process every vehicle
        System.out.println("VEHICLE FARE TEST");
        for (Vehicle vehicle : vehicles) {
            System.out.println("Vehicle information: ");
            System.out.println(vehicle.getDetails());
            System.out.print("Fare for 20km: GHS");
            System.out.println(vehicle.calculateFare(20));
        }

    }
}
