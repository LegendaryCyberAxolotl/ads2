package bank;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    // Bank init
    static Bank bank = new Bank();

    // Accounts
    static BankAccount[] accounts = {
            new BankAccount("Ivan", 10000),
            new BankAccount("Kamila", 200000),
            new BankAccount("Gleb", 100)
    };


    static void showMenu() {
        System.out.println(
                "Bank Menu\n" +
                        "1 - Enter Bank\n" +
                        "2 - Enter ATM\n" +
                        "3 - Admin Area\n" +
                        "4 - Exit"
        );
    }

    static void enterBank() {
        boolean run = true;
        while (run) {
            System.out.println(
                    "1 - Submit account opening request\n" +
                            "2 - Deposit money\n" +
                            "3 - Withdraw money\n" +
                            "4 - Exit"
            );
            String command = sc.nextLine().trim();
            switch (command) {
                case "1"-> bank.addAccountRequest(sc);
                case "2"-> bank.deposit(sc);
                case "3"-> bank.withdraw(sc);
                case "4"-> run = false;
                default-> System.out.println("Unknown command");
            }
        }
    }

    static void enterATM() {
        boolean run = true;
        while (run) {
            System.out.println(
                    "1 - Balance enquiry\n" +
                            "2 - Withdraw money\n" +
                            "3 - Exit"
            );
            String command = sc.nextLine().trim();
            switch (command) {
                case "1"-> bank.displayBalance(sc);
                case "2"-> bank.withdraw(sc);
                case "3"-> run = false;
                default-> System.out.println("Unknown command");
            }
        }
    }

    static void adminArea() {
        boolean run = true;
        while (run) {
            System.out.println(
                    "1 - Confirm account request\n" +
                            "2 - Reject account request\n" +
                            "3 - Display pending request\n" +
                            "4 - Add bill\n" +
                            "5 - Process bill payment\n" +
                            "6 - Display first bill\n" +
                            "7 - Display all accounts\n" +
                            "8 - Exit"
            );
            String command = sc.nextLine().trim();
            switch (command) {
                case "1"-> bank.processRequest(true);
                case "2"-> bank.processRequest(false);
                case "3"-> bank.displayRequest();
                case "4"-> bank.addBill(sc);
                case "5"-> bank.payBill();
                case "6"-> bank.displayBill();
                case "7"-> bank.displayAccs();
                case "8"-> run = false;
                default-> System.out.println("Unknown command");
            }
        }
    }

    public static void main(String[] args) {
         for (BankAccount acc : accounts) {
            bank.addAccount(acc);
        }

        bank.displayAccs();

        boolean run = true;
        while (run) {
            showMenu();
            String command = sc.nextLine().trim();
            switch (command) {
                case "1"-> enterBank();
                case "2"-> enterATM();
                case "3"-> adminArea();
                case "4"-> run = false;
                default-> System.out.println("Unknown command");
            }
        }
    }
}