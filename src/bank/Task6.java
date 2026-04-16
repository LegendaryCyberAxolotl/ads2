package bank;

import java.util.Scanner;

public class Task6 {
    static Scanner sc = new Scanner(System.in);

    // Bank init
    static Bank bank = new Bank();

    // Accounts
    static BankAccount[] accounts = {
            new BankAccount("Ivan", 10000),
            new BankAccount("Kamila", 200000),
            new BankAccount("Gleb", 100)
    };

    public static void main(String[] args) {
        for (BankAccount acc : accounts) {
            bank.addAccount(acc);
        }

        bank.displayAccs();
    }
}
