// Packages
package bank;

// java utils
import java.util.Queue;
import java.util.Scanner;
import java.util.LinkedList;
import java.util.Stack;

// My utils
import static my.util.StringUtils.*;

public class AccountRequest {
    private String initUsername;
    private int initBalance;

    public AccountRequest(String initUsername, int initBalance) {
        this.initUsername = capitalize(initUsername.trim().toLowerCase());
        this.initBalance = initBalance;
    }

    public String getUsername() {
        return initUsername;
    }

    public int getBalance() {
        return initBalance;
    }

    public void setUsername(String initUsername) {
        this.initUsername = initUsername;
    }

    public void setBalance(int initBalance) {
        this.initBalance = initBalance;
    }

    public static AccountRequest request(String username, int balance) {
        return new AccountRequest(username, balance);
    }

    @Override
    public String toString() {
        return String.format(
                "Username: %s\nBalance: %d",
                initUsername, initBalance);
    }
}
