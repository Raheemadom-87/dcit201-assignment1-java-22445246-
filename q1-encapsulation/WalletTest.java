// STUDENT NAME: RAHEEM NORTEI ADOM
// STUDENT ID: 22445246
// QUESTION NUMBER: 1

public class WalletTest {
    // We first create two wallets
    MoMoWallet mw1 = new MoMoWallet("Rashid","0244389570","1234");
    MoMoWallet mw2 = new MoMoWallet("Umar", "0534326119", "0246");



    public void main(String[] args) {
        // We first print their initial wallet details
        System.out.println("INITIAL WALLET DETAILS");
        System.out.println(mw1);
        System.out.println(mw2);

        // We now test for valid and invalid deposites
        System.out.println("\nDEPOSIT TESTS");
        System.out.println("Rashid deposits GHS 1000: " + mw1.deposit(3000));
        System.out.println("Rashid deposits GHS 0: " + mw1.deposit(0));
        System.out.println("Rashid's balance: GHS " + mw1.getBalance());

        // We now test for a successful withdrawal
        System.out.println("\nWITHDRAWAL TESTS");
        System.out.println("Withdrawal with wrong PIN: " + mw1.withdraw(350, "2908"));
        System.out.println("Withdrawal with correct PIN: " + mw1.withdraw(350, "1234"));
        System.out.println("Rashid's balance: GHS " + mw1.getBalance());

        // We now test for the transfer between wallets
        System.out.println("\nTRANSFER TEST");
        System.out.println("Rashid transfers GHS 190 to Umar: " + mw1.transfer(mw2, 190, "1234"));
        System.out.println("Rashid's balance: GHS " + mw1.getBalance());
        System.out.println("Umar's balance: GHS " + mw2.getBalance());

        // We now test for withdrawal greater than the balance
        System.out.println("\nINSUFFICIENT BALANCE TEST");
        System.out.println("Rashid withdraws GHS 4000: " + mw1.withdraw(4000, "1234"));
        System.out.println("Rashid's balance: GHS " + mw1.getBalance());

        // We now test for the daily withdrawal limit.
        // We would need to first deposit more money before we can test daily withdrawal limit
        System.out.println("\nDAILY LIMIT TEST");
        System.out.println("Rashid deposits GHS 5000: " + mw1.deposit(5000));
        System.out.println("Rashid withdraws GHS 4500: " + mw1.withdraw(4500, "1234"));
        System.out.println("Rashid's balance: GHS " + mw1.getBalance());

        // We now test for changing the PIN
        System.out.println("\nPIN CHANGE TEST");
        System.out.println("Change PIN with correct old PIN: " + mw1.changePin("1234", "1357"));
        System.out.println("Withdrawal with old PIN: " + mw1.withdraw(50, "1234"));
        System.out.println("Withdrawal with new PIN: " + mw1.withdraw(50, "1357"));

        // We now test for an invalid phone number using try-catch
        System.out.println("\nINVALID PHONE NUMBER TEST");
        try{
            MoMoWallet invalidWallet = new MoMoWallet("Invalid User", "1234567890", "1111");
            System.out.println(invalidWallet);

        } catch(IllegalArgumentException e){
            System.out.println("Invalid wallet creation rejected: " + e.getMessage());

        }

        // We finally print both wallets
        System.out.println("\nFINAL WALLET DETAILS");
        System.out.println(mw1);
        System.out.println(mw2);

        System.out.println("Rashid transaction count: " + mw1.getTransactionCount());
        System.out.println("Umar transaction count: " + mw2.getTransactionCount());

    }












}
