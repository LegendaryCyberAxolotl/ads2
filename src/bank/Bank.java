// Packages
package bank;

// java utils
import java.util.Queue;
import java.util.Scanner;
import java.util.LinkedList;
import java.util.Stack;

// My utils
import static bank.AccountRequest.request;
import static my.util.StringUtils.*;

public class Bank {
    private LinkedList<BankAccount> accounts = new LinkedList<>();
    private Stack<String> history = new Stack<>();
    private Queue<String> billQueue = new LinkedList<>();
    private Queue<AccountRequest> accountRequests = new LinkedList<>();
    private String lastDeletedOperation;
    private String lastProcessedBill;

    public Bank(){
        accounts = new LinkedList<>();
        history = new Stack<>();
        billQueue = new LinkedList<>();
        accountRequests = new LinkedList<>();
        lastDeletedOperation = "No transactions have been made yet";
        lastProcessedBill = "No bills in queue";
    }

    public String getLastDeletedOperation() {
        return lastDeletedOperation;
    }

    public String getLastProcessedBill() {
        return lastProcessedBill;
    }

    public void setLastDeletedOperation(String lastDeletedOperation) {
        this.lastDeletedOperation = lastDeletedOperation;
    }

    public void setLastProcessedBill(String lastProcessedBill) {
        this.lastProcessedBill = lastProcessedBill;
    }

    public void addAccount(BankAccount account) {
        accounts.add(account);
    }


    // Adds new account
    public void addAccountFromInput(Scanner sc){
        System.out.println("Enter a username:");
        String username = capitalize(sc.nextLine().trim().toLowerCase());

        System.out.println("Enter balance:");
        int balance = sc.nextInt();
        sc.nextLine();

        BankAccount acc = new BankAccount(username, balance);
        accounts.add(acc);
    }

    // Adding new user from request
    public void addAccount(String username, int balance) {
        BankAccount acc = new BankAccount(username, balance);
        accounts.add(acc);
    }

    // Displays all accounts
    public void displayAccs(){
        for (BankAccount acc : accounts){
            System.out.println(acc + "\n");
        }
    }

    // Display account balance
    public void displayBalance(Scanner sc) {
        System.out.println("Enter username: ");
        String username = capitalize(sc.nextLine().trim().toLowerCase());

        BankAccount acc = searchByUsername(username);
        if (acc != null) {
            System.out.println("User: " + acc.getUsername() + "\n" +
                                "Balance: " + acc.getBalance() + "\n"
            );
        }
        else {
            System.out.println("This account was not found");
        }
    }

    // Searching account by username
    public BankAccount searchByUsername(String username) {
        for (BankAccount acc : accounts) {
            if (acc.getUsername().equals(username)) {return acc;}
        }
        return null;
    }

    // Deposit
    public void deposit(Scanner sc) {
        System.out.println("Enter username: ");
        String username = capitalize(sc.nextLine().trim().toLowerCase());

        BankAccount acc = searchByUsername(username);

        System.out.println("Deposit: ");
        int money = sc.nextInt();
        sc.nextLine();

        if (acc != null) {
            acc.deposit(money);
            System.out.println("New balance:" + acc.getBalance());

            String op = capitalize(acc.opToString());
            String addOp = String.format(
                    "%s %d to %s",
                    op, money, username);

            addOperation(addOp);
        }
        else {
            System.out.println("This account was not found");
        }
    }

    // Withdraw
    public void withdraw(Scanner sc) {
        System.out.println("Enter username: ");
        String username = capitalize(sc.nextLine().trim().toLowerCase());

        BankAccount acc = searchByUsername(username);

        System.out.println("Withdraw: ");
        int money = sc.nextInt();
        sc.nextLine();

        if (acc != null) {
            acc.withdraw(money);
            System.out.println("New balance: " + acc.getBalance());

            String op = capitalize(acc.opToString());
            String addOp = String.format(
                    "%s %d from %s",
                    op, money, username);

            addOperation(addOp);
        }
        else {
            System.out.println("This account was not found");
        }
    }

    // Searching by account number
    public BankAccount searchByNumber(int number) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == number) {return acc;}
        }
        return null;
    }

    // Add operation to history
    public void addOperation(String operation) {
        history.push(operation);
    }

    // Undo last operation
    public void undoOperation() {
        String deleted;
        if (!history.isEmpty()) {
            setLastDeletedOperation(history.pop());
            System.out.println("Undo -> " + getLastDeletedOperation() + " removed");
        } else {
            setLastDeletedOperation("No transactions have been made yet");
            System.out.println(getLastDeletedOperation());
        }
    }

    // Display last transaction
    public void displayOperation() {
        if (!history.isEmpty()) {
            String last = history.peek();
            System.out.println("Last transaction: " + last);
        } else {
            System.out.println("No transactions have been made yet");
        }
    }

    // Add bill payment
    public void addBill(Scanner sc) {
        System.out.println("Enter bill to add to queue request (without word 'Bill'): ");
        String bill = capitalize(sc.nextLine().trim().toLowerCase()) + " Bill";

        billQueue.offer(bill);
        System.out.println("Added: " + capitalize(bill));
    }

    // Processing payment
    public void payBill() {
        String last = billQueue.poll();
        if (last != null) {
            setLastProcessedBill(last);
            history.add("Bill payment: " + last);
            System.out.println("Processing: " + getLastProcessedBill());
        } else {
            setLastProcessedBill("No bills in queue");
            System.out.println(getLastProcessedBill());
        }
    }

    // Display first bill in queue
    public void displayBill() {
        String display = billQueue.peek();
        if (display != null) {
            System.out.println("Remaining: " + display);
        } else {
            System.out.println("No bills in queue");
        }
    }

    // Add new account request
    public void addAccountRequest(Scanner sc) {
        System.out.println("Enter name: ");
        String username = capitalize(sc.nextLine().trim().toLowerCase());

        System.out.println("Enter balance: ");
        int balance = sc.nextInt();
        sc.nextLine();

        accountRequests.offer(request(username, balance));
    }

    // Processing request
    public void processRequest(boolean confirm) {
        AccountRequest last = accountRequests.poll();
        if (last == null) {
            System.out.println("No requests in queue");
            return;
        }
        if (confirm) {
            System.out.println("Processing:\n" + last);
            addAccount(last.getUsername(), last.getBalance());
        } else {
            System.out.println("Rejected:\n" + last);
        }
    }

    // Display pending request
    public void displayRequest() {
        AccountRequest display = accountRequests.peek();
        if (display != null) {
            System.out.println("Remaining:\n" + display);
        } else {
            System.out.println("No account requests");
        }
    }
}
