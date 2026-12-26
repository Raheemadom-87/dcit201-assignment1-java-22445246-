// STUDENT NAME: RAHEEM NORTEI ADOM
// STUDENT ID: 22445246
// QUESTION NUMBER: 3
public class CommissionEmployee extends Employee {
    // The additional properties
    private double salesTotal;
    private double commissionRate;

    // A constructor to initialize both the additional and inherited properties
    public CommissionEmployee(String name, String staffId, double monthlySalary, double salesTotal, double commissionRate){
        super(name,staffId,monthlySalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    // We write a getter for the additional fields
    public double getSalesTotal(){
        return salesTotal;
    }

    public double getCommissionRate(){
        return commissionRate;
    }

    // We now override calculatePay() and getRole()
    @Override
    public double calculatePay(){
        return super.calculatePay() + (salesTotal * commissionRate);
    }

    @Override
    public String getRole(){
        return "Commission";
    }

}
