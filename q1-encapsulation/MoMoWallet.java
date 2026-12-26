// STUDENT NAME: RAHEEM NORTEI ADOM
// STUDENT ID: 22445246
// QUESTION NUMBER: 1
public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    // We now write a constructor for the instance variables
    public MoMoWallet(String ownerName, String phoneNumber, String pin){
        if(ownerName == null || ownerName.isBlank()){
            throw new IllegalArgumentException("Account owner must have a name.");
        }
        if(phoneNumber == null || !phoneNumber.matches("0\\d{9}")){
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0.");
        }
        if(pin == null || !pin.matches("\\d{4}")){
            throw new IllegalArgumentException("Pin must be exactly 4 digits.");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    // This method rejects an amount of zero or less
    public boolean deposit(double amount){
        if(amount <= 0){
            return false; // This allows the method to return false when amount <= 0
        }
        balance += amount;
        transactionCount++;
        return true; // This allows the method to return true otherwise.
    }

    // We now write a method for withdrawing money
    public boolean withdraw(double amount, String pin){
        if(pin == null || !this.pin.equals(pin)){
            return false;
        }

        if(amount <= 0 || amount > balance){
            return false;
        }

        if(withdrawnToday + amount > DAILY_LIMIT){
            return false;
        }
        balance -= amount;
        this.withdrawnToday += amount;
        transactionCount++;
        return true;

    }

    // We now create a method for transferring
    public boolean transfer(MoMoWallet to, double amount, String pin){
        if(to == null || to == this){
           return false;
        }

        // The attempts for a withdrawal
        if(this.withdraw(amount,pin)){
            // The attempts to deposit into the receiver's wallet
            if(to.deposit(amount)){
                return true;
            } else{
                // If the receiver's deposit fails unexpectedly
                this.balance += amount;
                this.withdrawnToday -= amount;
                this.transactionCount--;
                return false;
            }
        }

        return false;
    }

    // We now write a method for changing Pin
    public boolean changePin(String oldPin, String newPin){
        if(oldPin == null || !this.pin.equals(oldPin)){
            return false;
        }

        if(newPin == null || !newPin.matches("\\d{4}")){
            return false;
        }
        this.pin = newPin;
        return true;
    }

    // We now provide getter for given variables
    public String getOwnerName(){
        return ownerName;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    public double getBalance(){
        return balance;
    }

    public int getTransactionCount(){
        return transactionCount;
    }

    public String getMaskedPhone(){
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString(){
        return String.format("%s (%s): GHS %.2f", ownerName,getMaskedPhone(), balance);
    }






}
