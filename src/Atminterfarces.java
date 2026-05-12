import java.util.Scanner;

public class Atminterfarces {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int Balance = 75000;
        int Option=0;
        int Pin = 2100;
        int Withdraw;
        int Deposit;
        int Account;
        int Pins;
        
        System.out.println("========================================================================");
        System.out.println("================================== ATM MENU ============================");
        System.out.println("========================================================================");
        System.out.println("========================================================================");
        System.out.println("=      1. Withdraw         2. Deposit         3. Check Balance         =");
        System.out.println("========================================================================");
        System.out.println("========================================================================");
        System.out.println("========================================================================");
        System.out.println("========================================================================");
        
        System.out.println("Choose Option 1 to Withdraw, 2 to Deposit and 3 to Check Balance");
        Option = input.nextInt();
        
            switch ( Option) {
                case 1 : {
                    System.out.println("Enter Account Number");
                    Account = input.nextInt();
                    
                    System.out.println("Enter Pin");
                    Pins = input.nextInt();
                    
                    if (Pins == Pin) {
                        
                    System.out.println("Enter amount to withdraw");
                    Withdraw = input.nextInt();
                    
                    Balance -= Withdraw;
                    System.out.println("Your account Balance is " + Balance);
                    
                    } else {
                        System.out.println("You have entered the wrong Account Number");
                        System.out.println("You have entered the wrong pin");
                    }
                    
                } break;
                
                case 2 : {
                    System.out.println("Enter Account Number");
                    Account = input.nextInt();
                    
                    System.out.println("Enter Pin");
                    Pins = input.nextInt();
                    
                    if (Pins == Pin) {
                        
                    System.out.println("Enter amount to deposit");
                    Deposit = input.nextInt();
                    
                    Balance += Deposit;
                    System.out.println("Your account Balance is " + Balance);
                    
                    } else {
                        System.out.println("You have entered the wrong Account Number");
                        System.out.println("You have entered the wrong pin");
                    }
                 } break;
                 
                default :
                {
                    System.out.println("Enter Account Number");
                    Account = input.nextInt();
                    
                    System.out.println("Enter Pin");
                    Pins = input.nextInt();
                   
                    if (Pins == Pin) {
                        
                    System.out.println("Your account Balance is " + Balance);
                    
                    } else {
                        System.out.println("You have entered the wrong Account Number");
                        System.out.println("You have entered the wrong pin");
                    }                   
                }
        }
    }
}