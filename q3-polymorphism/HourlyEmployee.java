// STUDENT NAME: RAHEEM NORTEI ADOM
// STUDENT ID: 22445246
// QUESTION NUMBER: 3
public class HourlyEmployee extends Employee {
    // The additional fields
    private double hourlyRate;
    private double hoursWorked;

    // A constructor that initializes both additional and inherited properties
    public HourlyEmployee(String name, String staffId, double monthlySalary, double hourlyRate, double hoursWorked){
        super(name, staffId, monthlySalary);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    // A getter for hours worked
    public double getHoursWorked(){
        return hoursWorked;
    }

    @Override
    public double calculatePay(){
        if(hoursWorked <= 160){
            return hoursWorked * hourlyRate;
        } else{
            double normalPay = 160 * hourlyRate;
            double overtimePay = (hoursWorked - 160) * (hourlyRate * 1.5);
            return normalPay + overtimePay; // This is the total pay
        }
    }

    @Override
    public String getRole(){
        return "Hourly";
    }





}
