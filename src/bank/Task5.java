package bank;

import java.util.Scanner;

public class Task5 {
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
            System.out.println("1 - Add account request\n" +
                    "2 - Confirm the request\n" +
                    "3 - Reject the request\n" +
                    "4 - Display pending request\n" +
                    "5 - Exit");

            String command = sc.nextLine();
            switch (command) {
                case "1"-> bank.addAccountRequest(sc);
                case "2"-> bank.processRequest(true);
                case "3"-> bank.processRequest(false);
                case "4"-> bank.displayRequest();
                case "5"-> run = false;
                default-> System.out.println("Unknown action");
            }
        }

    }
}
