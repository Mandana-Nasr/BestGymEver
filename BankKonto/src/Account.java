import java.util.ArrayList;
import java.util.Scanner;

public class Account {
    String accountNumber;
    int balance;

    public Account(String accountNumber, int balance) {
        if (accountNumber == null) {
            throw new IllegalArgumentException("Account number cannot be null");
        } else {
            this.accountNumber = accountNumber;
        }
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        } else {
            this.balance = balance;
        }
    }

    public void deposit(int amount) {
        if (amount < 0) {
            System.out.println("Deposited amount cannot be negative");
        } else {
            balance += amount;
        }
    }

    public void withdraw(int amount) {
        if (amount < 0) {
            System.out.println("Withdrawal amount cannot be negative");
        } else if(amount > balance) {
            System.out.println("Not enough balance!");

        }else{

            balance -= amount;
        }
    }

    public static void main(String[] args) {


        System.out.println("***********Welcome to MaNikki Bank**********");
        System.out.println("     How can we help you today? Press a number of task!");
        System.out.println("-------------------------------------------------------------");
        System.out.println("");
        Scanner input = new Scanner(System.in);

        String accountNumber = input.nextLine();
        int balance = input.nextInt();
        input.nextLine();

        ArrayList<Account> accounts = new ArrayList<>();


    }
}
