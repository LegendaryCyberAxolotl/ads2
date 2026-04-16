// Packages
package bank;

// java utils
import java.util.Locale;
import java.util.Scanner;
import java.util.Stack;

// My utils
import static my.util.StringUtils.*;

public class BankAccount {

    private int accountNumber;
    private static int num = 0;
    private String username;
    private int balance;
    private byte lastOperation;

    public BankAccount(String username, int balance) {
        accountNumber = num;
        this.username = capitalize(username.trim().toLowerCase());
        this.balance = balance;
        lastOperation = 0;
        num++;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getUsername() {
        return username;
    }

    public int getBalance() {
        return balance;
    }

    public byte getLastOperation() {
        return lastOperation;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public void setLastOperation(byte opID) {
        lastOperation = opID;
    }

    // Returns account info as an array of objects
    public Object[] getInfo() {
        return new Object[] {accountNumber, username, balance};
    }

    // Deposit money
    public void deposit(int money) {
        byte opID = 1; // ID of this operation is 0
        this.balance += money;
        setLastOperation(opID);
    }

    // Withdraw money
    public void withdraw(int money) {
        byte opID = 2; // ID of this operation is 1
        if (this.balance >= money) {
            this.balance -= money;
        }
        else {
            System.out.println("Not enough money on the balance");
        }
        setLastOperation(opID);
    }

    // Get name of an operation
    public String opToString() {
        byte opID = getLastOperation();
        return switch (opID) {
            case 0 -> "no operations have made yet";
            case 1 -> "deposit";
            case 2 -> "withdraw";
            default -> "unknown";
        };
    }

    // Returns a string with account data
    @Override
    public String toString() {
        return String.format(
                "User: %s\nAccount number: %d\nBalance: %d",
                username, accountNumber, balance);
    }
}
