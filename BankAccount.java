import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class BankAccount {
    String accountHolder;
    int accountNumber;
    double balance;
    boolean isActive;
    int pin;

public BankAccount( String accountHolder, int accountNumber, double balance, int pin)
{
    this.accountHolder = accountHolder;
    this.accountNumber = accountNumber;
    this.balance = balance;
    this.isActive = true;
    this.pin = pin;
}
public void deposit(double amount){
    balance = balance + amount;
    System.out.println("Deposited amount : Rs. " + amount);
    System.out.println("New balance : Rs. " + balance);

}
public void withdraw( double amount){
    if ( amount <= balance){
        balance = balance - amount;
        System.out.println("Withdraw :Rs. " + amount);
        System.out.println("New balance : Rs. " + balance);

    }
    else{
        System.out.println("Insufficient balance");
    }
}
public void checkBalance(){
    System.out.println("Your balance is : Rs . " + balance);

}
public void displayInfo(){
    System.out.println("Account Holder : "+ accountHolder);
    System.out.println("Account Number : "+ accountNumber);
    System.out.println("balance : "+ balance);
    System.out.println("Account Active : "+ isActive);
}
public void saveToFile(){
    try{
        FileWriter writer = new FileWriter("account.txt");
        writer.write(String.valueOf(balance));
        writer.close();
        System.out.println("Balance saved to file!");

    }catch(IOException e){
        System.out.println("Error saving to file : " + e.getMessage());

    }
}
public void loadFromFile(){
     try {
        File file = new File("account.txt");
        Scanner fileReader = new Scanner(file);
        balance = fileReader.nextDouble();
        fileReader.close();
        System.out.println("📂 Balance loaded from file: Rs. " + balance);
    } catch (FileNotFoundException e) {
        System.out.println(" No saved file found. Using default balance.");
    }
}
public boolean login( int enteredPin){
    if(enteredPin == pin){
        return true;
    }else{
        return false;
    }
}
}
