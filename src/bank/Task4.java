package bank;

import java.util.Scanner;

public class Task4 {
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
            System.out.println("1 - Add bill\n" +
                    "2 - Pay bill\n" +
                    "3 - Display last bill\n" +
                    "4 - Exit");

            String command = sc.nextLine();
            switch (command) {
                case "1"-> bank.addBill(sc);
                case "2"-> bank.payBill();
                case "3"-> bank.displayBill();
                case "4"-> run = false;
                default-> System.out.println("Unknown action");
            }
        }
    }
}
