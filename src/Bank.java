import java.util.*;

public class Bank {
    private HashMap<Integer, Account> accounts = new HashMap<>();
    private Random rand = new Random();

    public int createAccount(String name, int pin) {
        int accNum = 1000 + rand.nextInt(9000);
        Account acc = new Account(name, accNum, pin, 0.0);
        accounts.put(accNum, acc);
        return accNum;
    }

    public Account login(int accNum, int pin) {
        if (accounts.containsKey(accNum)) {
            Account acc = accounts.get(accNum);
            if (acc.getPin() == pin) return acc;
        }
        return null;
    }

    public Account getAccount(int accNum) {
        return accounts.get(accNum);
    }
}
