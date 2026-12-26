// STUDENT NAME: RAHEEM NORTEI ADOM
// STUDENT ID: 22445246
// QUESTION NUMBER: 3
public class Intern extends Employee {
    // The additional static variable
    private static final double FIXED_STIPEND = 1200.00;

    // A constructor
    public Intern(String name, String staffId){
        super(name, staffId, FIXED_STIPEND);
    }

    // We now override the getRole() method
    @Override
    public String getRole(){
        return "Intern";
    }

}
