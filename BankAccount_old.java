import java.util.Scanner;
public class BankAccount_old {
    public static void main(String[] args) {

        //account details
        String accountHolder = "Survi Basyal";
        int accountNumber = 1000000001;
        double balance = 50000.000;
        boolean isActive = true;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to My Bank!");
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Account Active : " + isActive);
// Loop starts
        boolean keepGoing = true;
        while (keepGoing){
            System.out.println("what do you want to do");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check balance");
            System.out.println("4. Exit");
            System.out.println("Enter your choice");
        
            int choice = scanner.nextInt();
        
            if (choice == 1){
               System.out.println("Enter deposit amount"); 
        double depositAmount = scanner.nextDouble();
        balance = balance + depositAmount;
        System.out.println("Deposited amount : Rs. " + depositAmount);
        

        // Display after deposit
        System.out.println("\n--- After Deposit ---");
        System.out.println("Deposited      : Rs. " + depositAmount);
        System.out.println("New Balance    : Rs. " + balance);
    
                    //withdraw
    }else if (choice == 2) {
        System.out.println("\n Enter withdraw amount: ");
         double withdrawAmount = scanner.nextDouble(); 
        
        if (withdrawAmount <= balance){
            balance = balance - withdrawAmount;
            System.out.println(" Withdrawn Rs. " + withdrawAmount);
            System.out.println(" New balance :Rs. " + balance);
        }
    
    else{
    
            System.out.println("\n Insufficient Amount! Cannot Withdraw : Rs. " + withdrawAmount);
        }
    }else if(choice == 3) {
            System.out.println("Your current balance is: Rs. " + balance);
        } else if(choice == 4){
            System.out.println("Thank you, see you again");
            keepGoing = false;
        }
    
        
            else{
                System.out.println("INVALID CHOICE");
                }       
                    
                    
}
    scanner.close();
    }
    
}

