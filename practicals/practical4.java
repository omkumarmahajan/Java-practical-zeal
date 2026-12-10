
import java.util.*;

class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String message) {
        super(message);
    }
}

class InvalidAmountException extends RuntimeException {
    InvalidAmountException(String message) {
        super(message);
    }
}

class Account {
    double amount = 0;
    int accountNo;
    String name;

    Account(double amount, int accountNo, String name ) {
        this.amount = amount;
        this.accountNo  = accountNo;
        this.name = name;

    }

    int getAccount(){
        return accountNo;
    }
    String getName(){
        return name;
    }
    void displayBal() {
        System.out.println("Account Holder Name : " + getName());
        System.out.println("Account Number : "+ getAccount());
        System.out.println("Available balance: " + amount);
    }

    void withdrawAmount(double wAmount) throws InsufficientBalanceException {
        if (wAmount > amount) {
            throw new InsufficientBalanceException("Insufficient Balance!!");
        }

        amount = amount - wAmount;
        System.out.println("Account Holder Name : " + getName());
        System.out.println("Account Number : "+ accountNo);
        System.out.println("Amount withdrawn successfully : " + wAmount);
    }

    void depositAmount(double dAmount) {
        if (dAmount <= 0) {
            throw new InvalidAmountException("Invalid amount");
        }

        amount = amount + dAmount;
        System.out.println("Account Holder Name : " + getName());
        System.out.println("Account Number : "+ accountNo); 
        System.out.println("Amount deposited : " + dAmount);
    }
}

public class practical4 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Account a = new Account(10000, 123456789, "OMKUMAR");
        int choice;

        do {
            System.out.println("1. Check Bal");
            System.out.println("2. Deposit Amount");
            System.out.println("3. Withdraw Amount");
            System.out.println("4. Exit");
            System.out.println("Enter Choice:");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    a.displayBal();
                    break;

                case 2:
                    System.out.println("Enter the amount you wanna deposit");
                    double dAmount = sc.nextDouble();

                    try {
                        a.depositAmount(dAmount);
                    }
                    catch (InvalidAmountException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    System.out.println("Enter Withdrawal amount:");
                    double wAmount = sc.nextDouble();

                    try {
                        a.withdrawAmount(wAmount);
                    }
                    catch (InsufficientBalanceException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4 :
                    System.out.println("Exiting.....");

            }

        } while (choice < 4);

        sc.close();
    }
}
