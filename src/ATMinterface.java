import javax.swing.JOptionPane;

public class ATMinterface {

    public static void main(String[] args) {
        
        double balance = 75000;
        int accountNumber = 113210252; // Removed leading 0 to avoid octal interpretation
        int pin = 2100;

        // Create the Menu String
        String menu = "============================\n"
                    + "          ATM MENU          \n"
                    + "============================\n"
                    + "1. Withdraw\n"
                    + "2. Deposit\n"
                    + "3. Check Balance\n\n"
                    + "Choose an option:";

        String inputOption = JOptionPane.showInputDialog(null, menu);
        
        if (inputOption == null) return; // Exit if user clicks cancel
        
        int option = Integer.parseInt(inputOption);

        // Common validation for all options
        String accInput = JOptionPane.showInputDialog("Enter Account Number:");
        int accountEntered = Integer.parseInt(accInput);

        if (accountEntered == accountNumber) {
            String pinInput = JOptionPane.showInputDialog("Enter 4-digit PIN:");
            int pinEntered = Integer.parseInt(pinInput);

            if (pinEntered == pin) {
                
                if (option == 1) { // Withdraw
                    String amountInput = JOptionPane.showInputDialog("Enter Amount to Withdraw:");
                    double withdraw = Double.parseDouble(amountInput);
                    if (withdraw <= balance) {
                        balance -= withdraw;
                        JOptionPane.showMessageDialog(null, "Withdrawal Successful!\nNew Balance: " + balance);
                    } else {
                        JOptionPane.showMessageDialog(null, "Insufficient Funds!");
                    }

                } else if (option == 2) { // Deposit
                    String amountInput = JOptionPane.showInputDialog("Enter Amount to Deposit:");
                    double deposit = Double.parseDouble(amountInput);
                    balance += deposit;
                    JOptionPane.showMessageDialog(null, "Deposit Successful!\nNew Balance: " + balance);

                } else if (option == 3) { // Check Balance
                    JOptionPane.showMessageDialog(null, "Your Current Balance is: " + balance);
                }

            } else {
                JOptionPane.showMessageDialog(null, "Wrong PIN!");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Invalid Account Number!");
        }

        JOptionPane.showMessageDialog(null, "Thank You for Visiting and have a nice day!\n/@/@/ ch@py /@/@/");
    }
}