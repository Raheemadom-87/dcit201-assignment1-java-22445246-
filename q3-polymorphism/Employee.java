public class Employee {
    // Properties of the class
    private String name;
    private String staffId;
    private double monthlySalary;

    // A constructor that initializes the properties
    public Employee(String name, String staffId, double monthlySalary){
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    // Getter for the name and ID
    public String getName(){
        return name;
    }

    public String getStaffId(){
    return staffId;
    }

    // We now write the calculatePay() method\
    public double calculatePay(){
        return monthlySalary;
    }

    public String getRole(){
        return "Salaried";
    }

    // We now override toString()
    @Override
    public String toString(){
        return String.format("Staff ID: %d | Name: %s | Role: %s | Pay: GHS %.2f", staffId, name, getRole(), calculatePay());
    }




}
