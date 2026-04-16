package bank;

import java.util.Scanner;

public class Task3 {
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

        boolean run = true;
        while (run) {
            System.out.println("1 - Deposit money\n" +
                    "2 - Withdraw money\n" +
                    "3 - Undo last transaction\n" +
                    "4 - display last transaction\n" +
                    "5 - Exit");

            String command = sc.nextLine();
            switch (command) {
                case "1"-> bank.deposit(sc);
                case "2"-> bank.withdraw(sc);
                case "3"-> bank.undoOperation();
                case "4"-> bank.displayOperation();
                case "5"-> run = false;
                default-> System.out.println("Unknown action");
            }
        }
    }
}
