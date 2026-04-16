package bank;

import java.util.Scanner;

public class Task1 {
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

        System.out.println("Accounts added successfully!");
        bank.displayAccs();

        boolean run = true;
        while (run) {
            System.out.println("1 - Add account\n" +
                    "2 - Display accounts\n" +
                    "3 - Search by username\n" +
                    "4 - Exit");

            String command = sc.nextLine();
            switch (command) {
                case "1"-> {
                    bank.addAccountFromInput(sc);
                }
                case "2"-> {
                    bank.displayAccs();
                }
                case "3"-> {
                    System.out.println("Enter username: ");
                    String username = sc.nextLine();
                    System.out.println(bank.searchByUsername(username));
                }
                case "4"-> run = false;
                default-> System.out.println("Unknown action");
            }
        }
    }
}
