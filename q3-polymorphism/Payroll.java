// STUDENT NAME: RAHEEM NORTEI ADOM
// STUDENT ID: 22445246
// QUESTION NUMBER: 3
public class Payroll {
    // We first write the static method for returning total pay of all staff
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (Employee e : staff) {
            if (e != null) {
                total += e.calculatePay();
            }
        }
        return total;
    }

    // We then write the static methods to return the overloaded bonus
    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.1;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100.0);
    }

    // We finally write the describe method
    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + h.getHoursWorked() + " hours.";
        } else if (e instanceof CommissionEmployee c) {
            return e.getName() + " sold a commission of GHS " + ((CommissionEmployee) e).getSalesTotal() * ((CommissionEmployee) e).getCommissionRate() + ".";
        } else if (e instanceof Intern r){
            return e.getName() + " is on a fixed amount.";
        }
        return "No information available on " + e.getName() + ".";
    }


}

