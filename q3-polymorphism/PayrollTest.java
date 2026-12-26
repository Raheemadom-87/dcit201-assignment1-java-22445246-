// STUDENT NAME: RAHEEM NORTEI ADOM
// STUDENT ID: 22445246
// QUESTION NUMBER: 3
public class PayrollTest {
    // We first create an object for each employee type
    Employee salaried = new Employee("Mustapha","22345654",3550.0);
    HourlyEmployee hourly = new HourlyEmployee("Ahmed","22335679",2500.0,1.25,200.0);
    CommissionEmployee commission = new CommissionEmployee("Ismail","22346436",4000.0,15.0,5.5);
    Intern intern = new Intern("Faiz","22335546");

    // We now store all four employees in a single Employee[] array
    Employee[] staff = {salaried, hourly, commission, intern};


    public void main(String[] args){
        // We now print every employee
        System.out.println("EMPLOYEE INFORMATION TEST");
        for(Employee employee : staff){
            System.out.println("Name: " + employee.getName() + " | ID: " + employee.getStaffId() + " | Role: " + employee.getRole());
        }

        // We now print the total payroll
        System.out.println("\nTOTAL PAYROLL TEST");
        for(Employee employee : staff){
            System.out.println(employee.getName()+"'s total payroll: GHS " + employee.calculatePay());
        }

        // We now print both versions of the bonus for one employee
        System.out.println("\nBONUS CALCULATION TEST (USING \"SALARIED\")");
        System.out.println("FIRST VERSION");
        System.out.println("GHS " + Payroll.calculateBonus(salaried));
        System.out.println("SECOND VERSION");
        System.out.println("GHS " + Payroll.calculateBonus(salaried,25.0));

        // We finally call describe for every employee
        System.out.println("\nEMPLOYEE DESCRIPTION TEST");
        for (Employee employee : staff){
            System.out.println("Employee info: " + Payroll.describe(employee));
        }

    }
}
