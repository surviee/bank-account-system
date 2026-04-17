import java.util.Scanner;

public class Main {
    public static void main ( String[] args){
        BankAccount account = new BankAccount("Survi Basyal", 111100001, 50000, 2345);
        account.loadFromFile();
        Scanner scanner = new Scanner(System.in);

        System.out.println(" Welcome to My Bank");
        account.displayInfo();

       // 🔐 PIN LOGIN (3 attempts allowed)
boolean loggedIn = false;

for (int i = 1; i <= 3; i++) {
    System.out.print("Enter your 4-digit PIN: ");
    int enteredPin = scanner.nextInt();

    if (account.login(enteredPin)) {
        System.out.println("✅ Login successful!\n");
        account.displayInfo();
        loggedIn = true;
        break;
    } else {
        int attemptsLeft = 3 - i;
        if (attemptsLeft > 0) {
            System.out.println("❌ Wrong PIN! " + attemptsLeft + " attempt(s) left.\n");
        }
    }
}

if (!loggedIn) {
    System.out.println("🚫 Too many wrong attempts! Account locked.");
    return;
}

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
                System.out.println("Enter deposit amount :Rs. ");
                double amount = scanner.nextDouble();
                account.deposit(amount);

            } else if(choice == 2){
                System.out.println("Enter withdraw amount :Rs. ");
                double amount = scanner.nextDouble();
                account.withdraw(amount);
            }else if ( choice == 3){
                account.checkBalance();

            }else if ( choice == 4){
                System.out.println("Thank you, See you again");
                account.saveToFile(); 
                keepGoing = false;

            }else{
                System.out.println("Invalid choice");
            }
        }
scanner.close();
    }
    
}
